#!/usr/bin/env python3
"""Extract every method defined in the FeatureHouse features folder.

Step 1 -- ``methods_by_feature.csv``: one row per method declared
in a ``.java`` file under ``coevolution/features/<Feature>/``, with
the feature, file name, class, method name and line.
Overriding/refining features repeat the same method, so they get
their own row here. Constructors are not included.

Step 2 -- ``methods_by_class_and_method.csv``: one row per
class + method combination, listing every feature that
implements/overrides it. Overloads (same class and method name,
different parameters) are merged into a single row.
By default only combinations occurring in at least ``MIN_FEATURES``
features are kept (methods occurring in a single feature are
filtered out) and rows are sorted by ``feature_count`` descending;
both can be disabled/changed via the ``MIN_FEATURES`` /
``SORT_BY_FEATURE_COUNT`` constants below or the ``--min-features`` /
``--no-sort-by-feature-count`` command-line options.

Step 3 -- The feature list in step 2 is ordered by the feature order
parsed from ``model.xml`` (see ``feature_order.py``).

Step-1 CSV columns: feature, file_name, file_path, class, method, line
Step-2 CSV columns: class, method, features, feature_count
  (``features`` is ``;``-separated, in model.xml feature order.)

Parsing notes (standard library only, no Java parser dependency):
  * Comments, string/char literals and annotations are blanked out
    first, so braces/parens inside them cannot confuse the scan.
  * A brace/type stack then decides what each ``{`` opens; only a
    declaration directly inside a type body counts as a method, so
    calls (``original(...)``, ``return foo(...)``, ``new X(...)``),
    control flow, field initialisers and lambdas are never mistaken
    for declarations. ``original()`` is a call into the previous
    feature's version of a method, not a declaration itself.
  * Constructors (no return type) are ignored.
  * Bodyless declarations (abstract/interface methods ending in ``;``)
    are included.
  * Methods of anonymous classes are attributed to a synthetic class
    ``EnclosingClass$anon<TypeName><N>`` (e.g.
    ``coevolution.life.Perception$anonPredicate1``), numbered per
    enclosing class and supertype per file; naming by supertype keeps
    the step-2 grouping stable across fragments (``$anon1`` alone
    would mean a Comparator in one feature and a Predicate in
    another). Nested named types use the Java canonical name, e.g.
    ``coevolution.environment.World.WorldListener``.
  * Some fragments omit the ``package`` line; the package is then
    taken from the directory path below the feature folder (which
    mirrors the package path in FeatureHouse projects).

Usage:
    python3 method_analysis/extract_featurehouse_methods.py
    python3 method_analysis/extract_featurehouse_methods.py --features-dir DIR \
        --model-xml PATH --methods-csv OUT1 --summary-csv OUT2
    # step 2 unfiltered + class/method order (the pre-filter behaviour):
    python3 method_analysis/extract_featurehouse_methods.py --min-features 1 \
        --no-sort-by-feature-count
"""

import argparse
import csv
import re
import sys
from pathlib import Path

from feature_order import order_features, parse_feature_order

# Identifiers that can never be a plain method name.
NOT_A_METHOD_NAME = {
    "if", "else", "for", "while", "do", "switch", "case", "catch",
    "try", "finally", "return", "new", "throw", "throws", "super",
    "this", "instanceof", "synchronized", "assert", "enum", "class",
    "interface", "extends", "implements", "break", "continue",
    "default", "goto", "const", "void", "public", "private",
    "protected", "static", "final", "abstract",
}

# Words that may not appear in a return type outside generic bounds.
NOT_IN_RETURN_TYPE = {
    "if", "else", "for", "while", "do", "switch", "case", "catch",
    "try", "finally", "return", "new", "throw", "throws", "super",
    "this", "instanceof", "assert", "break", "continue",
}

_MODIFIER_RE = re.compile(
    r"(?:public|private|protected|static|final|abstract|synchronized"
    r"|native|strictfp|default|transient|volatile)\b\s*"
)


# ----------------------------------------------------------------------
# Java source scrubbing (comments / literals / annotations)
# ----------------------------------------------------------------------

def _blank(text, start, end):
    return "".join(
        "\n" if ch == "\n" else " " for ch in text[start:end]
    )


def strip_comments_and_literals(text):
    """Blank comments and string/char/text-block literals.

    The result has the same length and newlines as the input, so
    offsets and line numbers stay valid.
    """
    out = []
    i, n = 0, len(text)
    while i < n:
        if text.startswith("//", i):
            j = text.find("\n", i)
            j = n if j == -1 else j
            out.append(_blank(text, i, j))
            i = j
        elif text.startswith("/*", i):
            j = text.find("*/", i + 2)
            j = n if j == -1 else j + 2
            out.append(_blank(text, i, j))
            i = j
        elif text.startswith('"""', i):
            j = text.find('"""', i + 3)
            j = n if j == -1 else j + 3
            out.append(_blank(text, i, j))
            i = j
        elif text[i] in "\"'":
            quote = text[i]
            j = i + 1
            while j < n and text[j] != quote and text[j] != "\n":
                j += 2 if text[j] == "\\" else 1
            j += 1 if j < n and text[j] == quote else 0
            out.append(_blank(text, i, j))
            i = j
        else:
            out.append(text[i])
            i += 1
    return "".join(out)


def strip_annotations(text):
    """Blank annotations (``@Name`` / ``@Name(...)``), preserving length.

    ``@interface`` declarations are left alone.  Blanking also removes
    braces inside annotation arguments (e.g. ``@X({"a"})``) that would
    otherwise look like block braces.
    """
    chars = list(text)
    i, n = 0, len(text)
    while i < n:
        if text[i] == "@" and i + 1 < n and (
            text[i + 1].isalpha() or text[i + 1] in "_$"
        ):
            j = i + 1
            while j < n and (text[j].isalnum() or text[j] in "_$."):
                j += 1
            if text[i + 1:j] == "interface":
                i = j
                continue
            k = j
            while k < n and text[k].isspace():
                k += 1
            end = j
            if k < n and text[k] == "(":
                depth = 0
                m = k
                while m < n:
                    if text[m] == "(":
                        depth += 1
                    elif text[m] == ")":
                        depth -= 1
                        if depth == 0:
                            break
                    m += 1
                end = m + 1
            for p in range(i, end):
                if chars[p] != "\n":
                    chars[p] = " "
            i = end
        else:
            i += 1
    return "".join(chars)


def clean_source(text):
    return strip_annotations(strip_comments_and_literals(text))


# ----------------------------------------------------------------------
# Method declaration parsing
# ----------------------------------------------------------------------

def _matching(text, open_index, opening, closing):
    depth = 0
    for i in range(open_index, len(text)):
        if text[i] == opening:
            depth += 1
        elif text[i] == closing:
            depth -= 1
            if depth == 0:
                return i
    return -1

def parse_method_header(header):
    """Parse a would-be method header.

    ``header`` is the scrubbed text since the previous ``;``/``{``/``}``.
    Returns a dict with name and name_offset (offset of the name within
    *header*), or None if the header is not a method declaration
    (field, call, control flow, constructor...).
    """
    if not header.strip():
        return None
    if "=" in header or "->" in header:
        return None  # field initialiser, assignment or lambda

    open_idx = header.find("(")
    if open_idx == -1:
        return None
    close_idx = _matching(header, open_idx, "(", ")")
    if close_idx == -1:
        return None

    after = header[close_idx + 1:].strip()
    if after:
        throws_re = (
            r"throws\s+[A-Za-z_$][\w$]*(?:\s*\.\s*[A-Za-z_$][\w$]*)*"
            r"(?:\s*<[^;{}]*>)?"
            r"(?:\s*,\s*[A-Za-z_$][\w$]*(?:\s*\.\s*[A-Za-z_$][\w$]*)*"
            r"(?:\s*<[^;{}]*>)?)*"
        )
        if not re.fullmatch(throws_re, after):
            return None

    # Work on the pre-'(' part, tracking the offset of the method name.
    pre = header[:open_idx]
    pos = len(pre) - len(pre.lstrip())
    s = pre.strip()
    while True:  # leading modifiers
        m = _MODIFIER_RE.match(s)
        if not m:
            break
        pos += m.end()
        s = s[m.end():]
    if s.startswith("<"):  # generic type parameters: <T extends ...>
        gt = _matching(s, 0, "<", ">")
        if gt == -1:
            return None
        pos += gt + 1
        s = s[gt + 1:]
        stripped = s.lstrip()
        pos += len(s) - len(stripped)
        s = stripped

    m = re.search(r"([A-Za-z_$][\w$]*)\s*$", s)
    if not m:
        return None
    name = m.group(1)
    if name in NOT_A_METHOD_NAME:
        return None
    if m.start(1) > 0 and s[m.start(1) - 1] not in " \t\r\n>]":
        return None  # e.g. "a.foo" -- a call, not a declaration
    name_offset = pos + m.start(1)

    rest = s[:m.start(1)].strip()  # the return type (modifiers already stripped above)

    if not rest:
        return None  # no return type: a constructor (or a bare call)
    if any(w in NOT_IN_RETURN_TYPE for w in re.findall(r"[A-Za-z_$][\w$]*", rest)):
        return None
    if not re.fullmatch(r"[\w$.<>,?\s\[\]]+", rest):
        return None

    return {"name": name, "name_offset": name_offset}


# ----------------------------------------------------------------------
# File scanning
# ----------------------------------------------------------------------

_NAMED_TYPE_RE = re.compile(
    r"(?<![\w$.])(?:class|interface|enum|record)\s+([A-Za-z_$][\w$]*)"
)
_ANON_TYPE_RE = re.compile(
    r"\bnew\s+([A-Za-z_$][\w$]*(?:\s*\.\s*[A-Za-z_$][\w$]*)*)"
    r"(?:\s*<.*>)?\s*\(.*\)\s*$",
    re.DOTALL,
)
_PACKAGE_RE = re.compile(r"^\s*package\s+([\w.]+)\s*;", re.MULTILINE)


def extract_methods_from_file(java_path, features_dir):
    """All method declarations in one .java fragment file."""
    features_dir = Path(features_dir)
    java_path = Path(java_path)
    rel = java_path.relative_to(features_dir)
    parts = rel.parts
    feature = parts[0] if len(parts) > 1 else ""
    # Directory path below the feature folder mirrors the package path.
    implied_package = ".".join(parts[1:-1]) if len(parts) > 2 else ""

    text = java_path.read_text(encoding="utf-8", errors="replace")
    clean = clean_source(text)
    m = _PACKAGE_RE.search(clean)
    package = m.group(1) if m else implied_package

    def qualify(chain):
        return f"{package}.{chain}" if package else chain

    records = []
    # Brace stack: canonical type name for a type body, None for any other block.
    stack = []
    anon_counters = {}
    header_start = 0

    def innermost_type():
        return next((e for e in reversed(stack) if e is not None), None)

    def record(header, header_start_idx):
        parent = innermost_type()
        parsed = parse_method_header(header)
        if parsed is None:
            return
        class_name = parent if parent is not None else qualify(java_path.stem)
        line = clean.count("\n", 0, header_start_idx + parsed["name_offset"]) + 1
        records.append({
            "feature": feature,
            "file_name": java_path.name,
            "file_path": rel.as_posix(),
            "class": class_name,
            "method": parsed["name"],
            "line": line,
        })

    for i, ch in enumerate(clean):
        if ch == "{":
            header = clean[header_start:i]
            anon = _ANON_TYPE_RE.search(header)
            named = None if anon else _NAMED_TYPE_RE.search(header)
            if anon:
                parent = innermost_type()
                parent_chain = parent if parent is not None else qualify(java_path.stem)
                anon_type = anon.group(1).replace(" ", "").rsplit(".", 1)[-1]
                counter_key = (parent_chain, anon_type)
                count = anon_counters.get(counter_key, 0) + 1
                anon_counters[counter_key] = count
                stack.append(f"{parent_chain}$anon{anon_type}{count}")
            elif named:
                parent = innermost_type()
                chain = f"{parent}.{named.group(1)}" if parent is not None \
                    else qualify(named.group(1))
                stack.append(chain)
            else:
                # Directly inside a type body: a method declaration.
                # (Initializer blocks etc. simply fail to parse as one.)
                if stack and stack[-1] is not None:
                    record(header, header_start)
                stack.append(None)
            header_start = i + 1
        elif ch == "}":
            if stack:
                stack.pop()
            header_start = i + 1
        elif ch == ";":
            if stack and stack[-1] is not None:
                # Bodyless declaration: abstract/interface method.
                record(clean[header_start:i], header_start)
            header_start = i + 1

    return records


# ----------------------------------------------------------------------
# Steps 1 + 2: collect and write both CSVs
# ----------------------------------------------------------------------

def collect_records(features_dir):
    records = []
    for java_path in sorted(Path(features_dir).rglob("*.java")):
        records.extend(extract_methods_from_file(java_path, features_dir))
    return records


def sort_records_by_feature_order(records, feature_order):
    rank = {name: i for i, name in enumerate(feature_order)}
    return sorted(
        records,
        key=lambda r: (
            rank.get(r["feature"], len(rank)),
            r["feature"] if r["feature"] not in rank else "",
            r["file_path"],
            r["line"],
        ),
    )


METHODS_FIELDNAMES = ["feature", "file_name", "file_path", "class", "method", "line"]
SUMMARY_FIELDNAMES = ["class", "method", "features", "feature_count"]


def write_csv(rows, fieldnames, out_path):
    with open(out_path, "w", newline="", encoding="utf-8") as f:
        writer = csv.DictWriter(f, fieldnames=fieldnames)
        writer.writeheader()
        writer.writerows(rows)


# Step-2 options (defaults; override with --min-features /
# --no-sort-by-feature-count on the command line).
MIN_FEATURES = 2  # keep only methods occurring in >= this many features; 1 disables filtering
SORT_BY_FEATURE_COUNT = True  # True: feature_count descending (ties: class, method); False: class, method


def summarize_by_class_and_method(records, feature_order,
                                  min_features=MIN_FEATURES,
                                  sort_by_feature_count=SORT_BY_FEATURE_COUNT):
    """Step 2: group by class + method name.

    Only combinations occurring in at least ``min_features`` features
    are kept (``min_features=1`` disables filtering).  Rows are sorted
    by ``feature_count`` descending when ``sort_by_feature_count`` is
    true, otherwise by class and method.
    """
    if min_features < 1:
        raise ValueError("min_features must be >= 1")
    groups = {}
    for r in records:
        key = (r["class"], r["method"])
        group = groups.setdefault(key, {"features": []})
        if r["feature"] not in group["features"]:
            group["features"].append(r["feature"])

    rows = []
    for (class_name, method), group in groups.items():
        features = order_features(group["features"], feature_order)  # step 3
        rows.append({
            "class": class_name,
            "method": method,
            "features": ";".join(features),
            "feature_count": len(features),
        })
    rows = [r for r in rows if r["feature_count"] >= min_features]
    if sort_by_feature_count:
        rows.sort(key=lambda r: (-r["feature_count"], r["class"], r["method"]))
    else:
        rows.sort(key=lambda r: (r["class"], r["method"]))
    return rows


# ----------------------------------------------------------------------
# CLI
# ----------------------------------------------------------------------

def _default_existing(candidates, fallback):
    for candidate in candidates:
        if candidate.exists():
            return candidate
    return fallback


def main(argv=None):
    script_dir = Path(__file__).resolve().parent
    cwd = Path.cwd()

    parser = argparse.ArgumentParser(
        description="Extract FeatureHouse feature methods into two CSVs."
    )
    parser.add_argument("--features-dir", default=None,
                        help="features folder (default: coevolution/features)")
    parser.add_argument("--model-xml", default=None,
                        help="FeatureHouse model.xml (default: coevolution/model.xml)")
    parser.add_argument("--methods-csv", "--out1", dest="methods_csv", default=None,
                        help="step-1 CSV output (default: methods_by_feature.csv)")
    parser.add_argument("--summary-csv", "--out2", dest="summary_csv", default=None,
                        help="step-2 CSV output (default: methods_by_class_and_method.csv)")
    parser.add_argument("--min-features", type=int, default=None,
                        help="step-2: only keep methods occurring in at least N features "
                             "(default: MIN_FEATURES; 1 disables filtering)")
    parser.add_argument("--sort-by-feature-count", action=argparse.BooleanOptionalAction,
                        default=None,
                        help="step-2: sort by feature_count descending "
                             "(default: on; use --no-sort-by-feature-count for class/method order)")
    args = parser.parse_args(argv)

    min_features = MIN_FEATURES if args.min_features is None else args.min_features
    if min_features < 1:
        parser.error("--min-features must be >= 1")
    sort_by_feature_count = SORT_BY_FEATURE_COUNT \
        if args.sort_by_feature_count is None else args.sort_by_feature_count

    features_dir = Path(args.features_dir) if args.features_dir else _default_existing(
        [cwd / "coevolution" / "features", script_dir.parent / "coevolution" / "features",
         cwd / "features", script_dir.parent / "features", script_dir / "features"],
        script_dir.parent / "coevolution" / "features",
    )
    model_xml = Path(args.model_xml) if args.model_xml else _default_existing(
        [cwd / "coevolution" / "model.xml", script_dir.parent / "coevolution" / "model.xml",
         cwd / "model.xml", script_dir.parent / "model.xml", script_dir / "model.xml"],
        script_dir.parent / "coevolution" / "model.xml",
    )
    methods_csv = Path(args.methods_csv) if args.methods_csv \
        else script_dir / "methods_by_feature.csv"
    summary_csv = Path(args.summary_csv) if args.summary_csv \
        else script_dir / "methods_by_class_and_method.csv"

    if not features_dir.is_dir():
        parser.error(f"features folder not found: {features_dir}")

    feature_order = parse_feature_order(model_xml)
    if not feature_order:
        print(f"warning: no feature order found in {model_xml}; "
              "features will be ordered alphabetically", file=sys.stderr)

    records = collect_records(features_dir)
    records = sort_records_by_feature_order(records, feature_order)
    write_csv(records, METHODS_FIELDNAMES, methods_csv)

    summary_rows = summarize_by_class_and_method(
        records, feature_order,
        min_features=min_features,
        sort_by_feature_count=sort_by_feature_count,
    )
    write_csv(summary_rows, SUMMARY_FIELDNAMES, summary_csv)

    features_seen = {r["feature"] for r in records}
    unknown = sorted(features_seen - set(feature_order))
    if unknown:
        print(f"warning: features not in model.xml feature order "
              f"(appended alphabetically): {', '.join(unknown)}", file=sys.stderr)

    java_files = sum(1 for _ in features_dir.rglob("*.java"))
    print(f"Scanned {java_files} .java files in {features_dir}")
    print(f"Step 1: {len(records)} method declarations "
          f"in {len(features_seen)} features -> {methods_csv}")
    print(f"Step 2: {len(summary_rows)} class+method combinations "
          f"(min_features={min_features}, "
          f"sort_by_feature_count={sort_by_feature_count}) -> {summary_csv}")
    return 0


if __name__ == "__main__":
    sys.exit(main())

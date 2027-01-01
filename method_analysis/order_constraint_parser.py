"""Parser for feature-ordering strings.

    sum   := order ('+' order)*
    order := atom ('<' atom)*          ('<' binds tighter than '+')
    atom  := NAME | '(' sum ')'
"""
import sys
import re
from dataclasses import dataclass
from typing import List, Tuple


# ---------- Syntax tree ----------
# features(): all names in the subtree
# firsts():   names with nothing before them inside the subtree
# lasts():    names with nothing after them inside the subtree
# constraints(): (before, after) pairs

@dataclass
class Feature:
    name: str

    def features(self) -> List[str]:
        return [self.name]
    
    def firsts(self) -> List[str]:
        return [self.name]
    
    def lasts(self) -> List[str]:
        return [self.name]
    
    def constraints(self) -> List[Tuple[str, str]]:
        return []


@dataclass
class Sum:
    """a + b + c: no order between the parts."""
    parts: List[object]

    def features(self) -> List[str]:
        return [f for p in self.parts for f in p.features()]

    def firsts(self) -> List[str]:
        return [f for p in self.parts for f in p.firsts()]

    def lasts(self) -> List[str]:
        return [f for p in self.parts for f in p.lasts()]

    def constraints(self) -> List[Tuple[str, str]]:
        return [c for p in self.parts for c in p.constraints()]


@dataclass
class Order:
    """a < b < c: each part comes before the next one."""
    parts: List[object]

    def features(self) -> List[str]:
        return [f for p in self.parts for f in p.features()]

    def firsts(self) -> List[str]:
        return self.parts[0].firsts()

    def lasts(self) -> List[str]:
        return self.parts[-1].lasts()

    def constraints(self) -> List[Tuple[str, str]]:
        inner = [c for p in self.parts for c in p.constraints()]
        between = [(a, b)
                   for left, right in zip(self.parts, self.parts[1:])
                   for a in left.lasts()
                   for b in right.firsts()]
        return inner + between


# ---------- Parser ----------

def tokenize(text: str) -> List[str]:
    return re.findall(r"[A-Za-z]+|\S", text)


def parse_sum(tokens: List[str]):
    parts = [parse_order(tokens)]
    while tokens and tokens[0] == "+":
        tokens.pop(0)
        parts.append(parse_order(tokens))
    return parts[0] if len(parts) == 1 else Sum(parts)


def parse_order(tokens: List[str]):
    parts = [parse_atom(tokens)]
    while tokens and tokens[0] == "<":
        tokens.pop(0)
        parts.append(parse_atom(tokens))
    return parts[0] if len(parts) == 1 else Order(parts)


def parse_atom(tokens: List[str]):
    if not tokens:
        raise SyntaxError("Unexpected end of input")
    token = tokens.pop(0)
    if token == "(":
        node = parse_sum(tokens)
        if not tokens or tokens.pop(0) != ")":
            raise SyntaxError("Missing ')'")
        return node
    if re.fullmatch(r"[A-Za-z]+", token):
        return Feature(token)
    raise SyntaxError(f"Unexpected token {token!r}")


def parse_line(line: str):
    tokens = tokenize(line)
    tree = parse_sum(tokens)
    if tokens:
        raise SyntaxError(f"Unexpected token {tokens[0]!r}")
    return tree


def parse_grammar(text: str) -> Tuple[object, List[str], List[Tuple[str, str]]]:
    """Parse one expression per line.

    Returns (tree, features, constraints), without duplicates.
    """
    trees = [parse_line(line) for line in text.splitlines() if line.strip()]
    tree = Sum(trees)
    features = list(dict.fromkeys(tree.features()))
    constraints = list(dict.fromkeys(tree.constraints()))
    return tree, features, constraints


if __name__ == "__main__":
    if len(sys.argv) >= 2:
        example = sys.argv[1]
    else:
        example = """
        Base < Energy < (Food+Hunting+WaterNeed) < BirthRightAway < Sleep < ShortTermMemory
        """
    _, features, constraints = parse_grammar(example)
    print("Features:", features)
    print("Constraints:")
    for before, after in constraints:
        print(f"  {before} < {after}")
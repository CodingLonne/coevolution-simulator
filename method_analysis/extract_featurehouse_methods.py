import csv
import re
import sys
from pathlib import Path
from typing import List, Tuple
from feature_order import get_feature_order, order_features

# modifier, optional static/return type words, method name, opening bracket
METHOD = re.compile(
    r"^\s*(?:public|private|protected)\s+(?:[\w<>\[\],.?]+\s+)*?(\w+)\s*\("
)



def get_method_occurances() -> List[Tuple[str, str, str, int]]:
    # returns method occurances in the following format:
    # [(class_name, method_name, feature_name, line_number), ...]
    result = []

    features = Path("coevolution/features")

    for path in features.rglob("*.java"):
        with open(path, encoding="utf-8", errors="ignore") as source:
            for number, line in enumerate(source, 1):
                match = METHOD.match(line)
                if match:
                    feature = path.relative_to(features).parts[0]
                    result.append((path.stem, match[1], feature, number))
    return result

def save_method_occurances(method_occurances: List[Tuple[str, str, str, int]]) -> None:
    with open("method_analysis/all_methods.csv", "w", newline="", encoding="utf-8") as out:
        
        writer = csv.writer(out)
        writer.writerow(["class", "function", "feature", "line"])

        for occurance in method_occurances:
            writer.writerow(list(occurance))

def get_overridden_methods(method_occurances: List[Tuple[str, str, str, int]]) -> List[Tuple[str, str, str]]:
    # returns [(class_name, method_name, overriding_features), ...]
    grouped = {}
    for class_name, method, feature, _ in method_occurances:
        grouped.setdefault((class_name, method), set()).add(feature)

    feature_order = get_feature_order()

    return [
        (class_name, method, ";".join(order_features(list(features), feature_order)))
        for (class_name, method), features in grouped.items()
    ]


def write_overridden_methods(grouped_method_occurances: List[Tuple[str, str, str]]) -> None:
    with open("method_analysis/grouped_methods.csv", "w", newline="", encoding="utf-8") as out:
        writer = csv.writer(out)
        writer.writerow(["class_name", "method_name", "overriding_features"])
        writer.writerows(grouped_method_occurances)

def sort_tuples(tuples: List[Tuple[str, str, str]]) -> List[Tuple[str, str, str]]:
    return sorted(tuples)

def filter_min_features(grouped: List[Tuple[str, str, str]], min_features: int) -> List[Tuple[str, str, str]]:
    return [
        entry for entry in grouped
        if len(entry[2].split(";")) >= min_features
    ]

if __name__ == "__main__":
    method_occurances = get_method_occurances()
    save_method_occurances(method_occurances)
    grouped_method_occurances = sort_tuples(filter_min_features(get_overridden_methods(method_occurances), 2))
    write_overridden_methods(grouped_method_occurances)
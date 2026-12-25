import csv
import re
import sys
from pathlib import Path
from feature_order import get_feature_order, order_features

# modifier, optional static/return type words, method name, opening bracket
METHOD = re.compile(
    r"^\s*(?:public|private|protected)\s+(?:[\w<>\[\],.?]+\s+)*?(\w+)\s*\("
)



def get_method_occurances():
    # returns method occurances in the following format:
    # [(method_name, class_name, feature_name, line_number), ...]
    result = []

    features = Path("coevolution/features")

    for path in features.rglob("*.java"):
        with open(path, encoding="utf-8", errors="ignore") as source:
            for number, line in enumerate(source, 1):
                match = METHOD.match(line)
                if match:
                    feature = path.relative_to(features).parts[0]
                    result.append((match[1], path.stem, feature, number))
    return result

def save_method_occurances(method_occurances):
    with open("method_analysis/all_methods.csv", "w", newline="", encoding="utf-8") as out:
        
        writer = csv.writer(out)
        writer.writerow(["function", "class", "feature", "line"])

        for occurance in method_occurances:
            writer.writerow(list(occurance))

def get_overridden_methods(method_occurances):
    # returns [(method_name, class_name, overriding_features), ...]
    grouped = {}
    for method, class_name, feature, _ in method_occurances:
        grouped.setdefault((method, class_name), set()).add(feature)

    feature_order = get_feature_order()

    return [
        (method, class_name, ";".join(order_features(list(features), feature_order)))
        for (method, class_name), features in grouped.items()
    ]


def write_overridden_methods(grouped_method_occurances):
    with open("method_analysis/grouped_methods.csv", "w", newline="", encoding="utf-8") as out:
        writer = csv.writer(out)
        writer.writerow(["method_name", "class_name", "overriding_features"])
        writer.writerows(grouped_method_occurances)

if __name__ == "__main__":
    method_occurances = get_method_occurances()
    save_method_occurances(method_occurances)
    grouped_method_occurances = get_overridden_methods(method_occurances)
    write_overridden_methods(grouped_method_occurances)
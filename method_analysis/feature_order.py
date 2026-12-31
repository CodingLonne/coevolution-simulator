"""Feature order from a FeatureHouse ``model.xml`` (step 3).

Split out of ``extract_featurehouse_methods.py`` so the XML parsing
can be reused/tested independently of the Java-source scanning.
"""

import xml.etree.ElementTree as ET


def get_feature_order():
    root = ET.parse("coevolution/model.xml").getroot()
    return [f.get("name") for f in root.findall("./featureOrder/feature")]


def order_features(features, feature_order):
    """Deduplicate *features* and sort them by *feature_order*.

    Features missing from the order go last, alphabetically.
    """
    rank = {name: i for i, name in enumerate(feature_order)}
    unique = list(dict.fromkeys(features))
    return sorted(unique, key=lambda f: (rank.get(f, len(rank)), f))


if __name__ == "__main__":
    for feature in get_feature_order():
        print(feature)
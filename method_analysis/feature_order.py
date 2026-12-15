"""Feature order from a FeatureHouse ``model.xml`` (step 3).

Split out of ``extract_featurehouse_methods.py`` so the XML parsing
can be reused/tested independently of the Java-source scanning.
"""

import xml.etree.ElementTree as ET
from pathlib import Path


def _local_name(tag):
    """Strip an XML namespace, if any."""
    return tag.rsplit("}", 1)[-1]


def parse_feature_order(model_xml_path):
    """Return the feature order from a FeatureHouse ``model.xml``.

    Primary source is the explicit ``<featureOrder>`` element (in this
    project ``<featureOrder userDefined="true">``), in document order.
    If it is absent/empty, fall back to a pre-order traversal of the
    ``<struct>`` element (parent features before their children, in
    document order).  Returns ``[]`` if the file is missing or has
    neither element.
    """
    path = Path(model_xml_path)
    if not path.is_file():
        return []
    root = ET.parse(path).getroot()

    for elem in root.iter():
        if _local_name(elem.tag) == "featureOrder":
            order = []
            for child in elem:
                name = child.get("name")
                if name and name not in order:
                    order.append(name)
            if order:
                return order

    for elem in root.iter():
        if _local_name(elem.tag) == "struct":
            order = []
            for node in elem.iter():
                if _local_name(node.tag) in ("and", "or", "alt", "feature"):
                    name = node.get("name")
                    if name and name not in order:
                        order.append(name)
            return order

    return []


def order_features(features, feature_order):
    """Deduplicate *features* and sort them by *feature_order*.

    Features missing from the order go last, alphabetically.
    """
    rank = {name: i for i, name in enumerate(feature_order)}
    unique = list(dict.fromkeys(features))
    return sorted(unique, key=lambda f: (rank.get(f, len(rank)), f))

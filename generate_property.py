import sys
from typing import Literal

# script written by ai to make development easier

_TYPE_MAP = {
    "int": ("IntegerProperty", "SimpleIntegerProperty", "int", "0"),
    "double": ("DoubleProperty", "SimpleDoubleProperty", "double", "0.0"),
    "bool": ("BooleanProperty", "SimpleBooleanProperty", "boolean", "false"),
    "str": ("StringProperty", "SimpleStringProperty", "String", '""'),
}

def _imports(prop_class: str, simple_prop_class: str) -> str:
    return (
        f"import javafx.beans.property.{prop_class};\n"
        f"import javafx.beans.property.{simple_prop_class};\n"
    )

def generate_property(name: str, kind: Literal["int", "double", "str", "bool"]) -> str:
    prop_class, simple_prop_class, java_type, default = _TYPE_MAP[kind]
    capitalized = name[0].upper() + name[1:]

    return _imports(prop_class, simple_prop_class) + (
        f"\n"
        f"private {prop_class} {name};\n"
        f"public CentralConfig() {{\n"
        f"    this.{name} = new {simple_prop_class}({default});\n"
        f"    addConfig(\"{name}\", this.{name});\n"
        f"}}\n"
        f"\n"
        f"public {java_type} get{capitalized}() {{\n"
        f"    return {name}.get();\n"
        f"}}\n"
        f"\n"
        f"public void set{capitalized}({java_type} {name}) {{\n"
        f"    this.{name}.set({name});\n"
        f"}}\n"
        f"\n"
        f"public {prop_class} {name}Property() {{\n"
        f"    return {name};\n"
        f"}}"
    )


if __name__ == "__main__":
    if len(sys.argv) != 3:
        print("Usage: python3 generate_property.py <name> <kind>", file=sys.stderr)
        print("  kind: int | double | str | bool", file=sys.stderr)
        sys.exit(1)

    name = sys.argv[1]
    kind = sys.argv[2]

    try:
        print(generate_property(name, kind))
    except KeyError:
        print(f"Error: kind must be one of: int, double, str, bool (got '{kind}')", file=sys.stderr)
        sys.exit(1)

package coevolution;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;

public class CentralConfig {
	private DoubleProperty enumMutationChanceProperty;
	public CentralConfig() {
	    this.enumMutationChanceProperty = new SimpleDoubleProperty(0.05);
	}

	public double getEnumMutationChance() {
	    return enumMutationChanceProperty.get();
	}

	public void setEnumMutationChance(double enumMutationChance) {
	    enumMutationChanceProperty.set(enumMutationChance);
	}

	public DoubleProperty enumMutationChanceProperty() {
	    return enumMutationChanceProperty;
	}
}

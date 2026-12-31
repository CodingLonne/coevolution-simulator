package coevolution;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;

public class CentralConfig {
	private DoubleProperty enumMutationChance;
	public CentralConfig() {
	    this.enumMutationChance = new SimpleDoubleProperty(0.05);
		addConfig("enumMutationChance", this.enumMutationChance);
	}

	public double getEnumMutationChance() {
	    return enumMutationChance.get();
	}

	public void setEnumMutationChance(double enumMutationChance) {
	    this.enumMutationChance.set(enumMutationChance);
	}

	public DoubleProperty enumMutationChanceProperty() {
	    return enumMutationChance;
	}
}

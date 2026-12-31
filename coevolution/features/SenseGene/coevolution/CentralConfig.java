package coevolution;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;

public class CentralConfig {
	private DoubleProperty defaultSense;
	private DoubleProperty senseCostPerUnit;
	
	public CentralConfig() {
	    this.defaultSense = new SimpleDoubleProperty(200);
	    this.senseCostPerUnit = new SimpleDoubleProperty(0.005);
		addConfig("defaultSense", this.defaultSense);
		addConfig("senseCostPerUnit", this.senseCostPerUnit);
	}

	public double getDefaultSense() {
	    return defaultSense.get();
	}

	public void setDefaultSense(double defaultSense) {
	    this.defaultSense.set(defaultSense);
	}

	public DoubleProperty defaultSenseProperty() {
	    return defaultSense;
	}
	
	public double getSenseCostPerUnit() {
	    return senseCostPerUnit.get();
	}

	public void setSenseCostPerUnit(double senseCostPerUnit) {
	    this.senseCostPerUnit.set(senseCostPerUnit);
	}

	public DoubleProperty senseCostPerUnitProperty() {
	    return senseCostPerUnit;
	}
}

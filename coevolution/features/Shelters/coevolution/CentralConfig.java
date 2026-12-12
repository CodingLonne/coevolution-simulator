package coevolution;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class CentralConfig {
	// radius of a shelter per creature it can hold
	private DoubleProperty defaultShelterRadiusProperty;
	// how many creatures fit in one shelter
	private IntegerProperty shelterCapacityProperty;
	// how many shelters are placed in the world at startup
	private IntegerProperty shelterCountProperty;
	
	public CentralConfig() {
		this.defaultShelterRadiusProperty = new SimpleDoubleProperty(25);
		this.shelterCapacityProperty = new SimpleIntegerProperty(2);
		this.shelterCountProperty = new SimpleIntegerProperty(3);
	}
	
	public double getDefaultShelterRadius() {
		return defaultShelterRadiusProperty.get();
	}
	
	public void setDefaultShelterRadius(double defaultRadius) {
		defaultShelterRadiusProperty.set(defaultRadius);
	}

	public DoubleProperty defaultShelterRadiusProperty() {
		return defaultShelterRadiusProperty;
	}
	
	public int getShelterCapacity() {
		return shelterCapacityProperty.get();
	}
	
	public void setShelterCapacity(int capacity) {
		shelterCapacityProperty.set(capacity);
	}
	
	public IntegerProperty shelterCapacityProperty() {
		return shelterCapacityProperty;
	}
	
	public int getShelterCount() {
		return shelterCountProperty.get();
	}
	
	public void setShelterCount(int count) {
		shelterCountProperty.set(count);
	}
	
	public IntegerProperty shelterCountProperty() {
		return shelterCountProperty;
	}
}

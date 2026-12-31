package coevolution;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class CentralConfig {
	// radius of a shelter
	private DoubleProperty defaultShelterRadius;
	// how many creatures fit in one shelter
	private IntegerProperty shelterCapacity;
	// how many shelters are placed in the world at startup
	private IntegerProperty shelterCount;
	
	public CentralConfig() {
		this.defaultShelterRadius = new SimpleDoubleProperty(25);
		this.shelterCapacity = new SimpleIntegerProperty(2);
		this.shelterCount = new SimpleIntegerProperty(3);
		addConfig("defaultShelterRadius", this.defaultShelterRadius);
		addConfig("shelterCapacity", this.shelterCapacity);
		addConfig("shelterCount", this.shelterCount);
	}
	
	public double getDefaultShelterRadius() {
		return defaultShelterRadius.get();
	}
	
	public void setDefaultShelterRadius(double defaultRadius) {
		this.defaultShelterRadius.set(defaultRadius);
	}

	public DoubleProperty defaultShelterRadiusProperty() {
		return defaultShelterRadius;
	}
	
	public int getShelterCapacity() {
		return shelterCapacity.get();
	}
	
	public void setShelterCapacity(int shelterCapacity) {
		this.shelterCapacity.set(shelterCapacity);
	}
	
	public IntegerProperty shelterCapacityProperty() {
		return shelterCapacity;
	}
	
	public int getShelterCount() {
		return shelterCount.get();
	}
	
	public void setShelterCount(int shelterCount) {
		this.shelterCount.set(shelterCount);
	}
	
	public IntegerProperty shelterCountProperty() {
		return shelterCount;
	}
}

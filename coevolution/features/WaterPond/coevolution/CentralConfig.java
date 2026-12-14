package coevolution;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class CentralConfig {
	// how many ponds are placed in the world at startup
	private IntegerProperty waterPondCountProperty;
	// radius of a pond
	private DoubleProperty waterPondRadiusProperty;
	
	public CentralConfig() {
		this.waterPondCountProperty = new SimpleIntegerProperty(2);
		this.waterPondRadiusProperty = new SimpleDoubleProperty(80);
	}
	
	public int getWaterPondCount() {
		return waterPondCountProperty.get();
	}
	
	public void setWaterPondCount(int count) {
		waterPondCountProperty.set(count);
	}
	
	public IntegerProperty waterPondCountProperty() {
		return waterPondCountProperty;
	}
	
	public double getWaterPondRadius() {
		return waterPondRadiusProperty.get();
	}
	
	public void setWaterPondRadius(double radius) {
		waterPondRadiusProperty.set(radius);
	}
	
	public DoubleProperty waterPondRadiusProperty() {
		return waterPondRadiusProperty;
	}
}

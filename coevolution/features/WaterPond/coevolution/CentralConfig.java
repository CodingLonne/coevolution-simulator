package coevolution;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class CentralConfig {
	// how many ponds are placed in the world at startup
	private IntegerProperty waterPondCount;
	// radius of a pond
	private DoubleProperty waterPondRadius;
	
	public CentralConfig() {
		this.waterPondCount = new SimpleIntegerProperty(2);
		this.waterPondRadius = new SimpleDoubleProperty(80);
		addConfig("waterPondCount", this.waterPondCount);
		addConfig("waterPondRadius", this.waterPondRadius);
	}
	
	public int getWaterPondCount() {
		return waterPondCount.get();
	}
	
	public void setWaterPondCount(int waterPondCount) {
		this.waterPondCount.set(waterPondCount);
	}
	
	public IntegerProperty waterPondCountProperty() {
		return waterPondCount;
	}
	
	public double getWaterPondRadius() {
		return waterPondRadius.get();
	}
	
	public void setWaterPondRadius(double waterPondRadius) {
		this.waterPondRadius.set(waterPondRadius);
	}
	
	public DoubleProperty waterPondRadiusProperty() {
		return waterPondRadius;
	}
}

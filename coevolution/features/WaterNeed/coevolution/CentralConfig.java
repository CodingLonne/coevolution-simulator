package coevolution;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class CentralConfig {
	private IntegerProperty waterRequiredForSurvival;
	
	public CentralConfig() {
		this.waterRequiredForSurvival = new SimpleIntegerProperty(1);
		addConfig("waterRequiredForSurvival", this.waterRequiredForSurvival);
	}
	
	public int getWaterRequiredForSurvival() {
		return waterRequiredForSurvival.get();
	}
	
	public void setWaterRequiredForSurvival(int waterRequiredForSurvival) {
		this.waterRequiredForSurvival.set(waterRequiredForSurvival);
	}
	
	public IntegerProperty waterRequiredForSurvivalProperty() {
		return waterRequiredForSurvival;
	}
}

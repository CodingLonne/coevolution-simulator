package coevolution;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class CentralConfig {
	private IntegerProperty waterRequiredForSurvivalProperty;
	
	public CentralConfig() {
		this.waterRequiredForSurvivalProperty = new SimpleIntegerProperty(1);
	}
	
	public int getWaterRequiredForSurvival() {
		return waterRequiredForSurvivalProperty.get();
	}
	
	public void setWaterRequiredForSurvival(int amount) {
		waterRequiredForSurvivalProperty.set(amount);
	}
	
	public IntegerProperty waterRequiredForSurvivalProperty() {
		return waterRequiredForSurvivalProperty;
	}
}

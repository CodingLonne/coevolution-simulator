package coevolution;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class CentralConfig {
	private IntegerProperty minPreyFoodValue;
	public CentralConfig() {
	    this.minPreyFoodValue = new SimpleIntegerProperty(1);
		addConfig("minPreyFoodValue", this.minPreyFoodValue);
	}

	public int getMinPreyFoodValue() {
	    return minPreyFoodValue.get();
	}

	public void setMinPreyFoodValue(int minPreyFoodValue) {
	    this.minPreyFoodValue.set(minPreyFoodValue);
	}

	public IntegerProperty minPreyFoodValueProperty() {
	    return minPreyFoodValue;
	}
}

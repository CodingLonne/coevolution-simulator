package coevolution;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class CentralConfig {
	private IntegerProperty minPreyFoodValueProperty;
	public CentralConfig() {
	    this.minPreyFoodValueProperty = new SimpleIntegerProperty(1);
	}

	public int getMinPreyFoodValue() {
	    return minPreyFoodValueProperty.get();
	}

	public void setMinPreyFoodValue(int minPreyFoodValue) {
	    minPreyFoodValueProperty.set(minPreyFoodValue);
	}

	public IntegerProperty minPreyFoodValueProperty() {
	    return minPreyFoodValueProperty;
	}
}

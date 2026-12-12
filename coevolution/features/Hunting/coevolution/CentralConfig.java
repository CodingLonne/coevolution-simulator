package coevolution;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class CentralConfig {
    private IntegerProperty minPreyEnergyValueProperty;
    public CentralConfig() {
        this.minPreyEnergyValueProperty = new SimpleIntegerProperty(200);
    }

    public int getMinPreyEnergyValue() {
        return minPreyEnergyValueProperty.get();
    }

    public void setMinPreyEnergyValue(int minPreyEnergyValue) {
        minPreyEnergyValueProperty.set(minPreyEnergyValue);
    }

    public IntegerProperty minPreyEnergyValueProperty() {
        return minPreyEnergyValueProperty;
    }
}

package coevolution;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class CentralConfig {
    private IntegerProperty minPreyEnergyValue;
    public CentralConfig() {
        this.minPreyEnergyValue = new SimpleIntegerProperty(200);
        addConfig("minPreyEnergyValue", this.minPreyEnergyValue);
    }

    public int getMinPreyEnergyValue() {
        return minPreyEnergyValue.get();
    }

    public void setMinPreyEnergyValue(int minPreyEnergyValue) {
        this.minPreyEnergyValue.set(minPreyEnergyValue);
    }

    public IntegerProperty minPreyEnergyValueProperty() {
        return minPreyEnergyValue;
    }
}

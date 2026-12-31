package coevolution;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class CentralConfig {
    private DoubleProperty fullEnergy;
    private DoubleProperty creatureDensity;

    public CentralConfig() {
        this.fullEnergy = new SimpleDoubleProperty(2000);
        this.creatureDensity = new SimpleDoubleProperty(0.0001);
        addConfig("fullEnergy", this.fullEnergy);
        addConfig("creatureDensity", this.creatureDensity);
    }

    public double getFullEnergy() {
        return fullEnergy.get();
    }

    public void setFullEnergy(double fullEnergy) {
    	this.fullEnergy.set(fullEnergy);
    }

    public DoubleProperty fullEnergyProperty() {
        return fullEnergy;
    }

    public double getCreatureDensity() {
        return creatureDensity.get();
    }

    public void setCreatureDensity(double creatureDensity) {
        this.creatureDensity.set(creatureDensity);
    }

    public DoubleProperty creatureDensityProperty() {
        return creatureDensity;
    }
}

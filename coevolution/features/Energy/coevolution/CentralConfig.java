import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class CentralConfig {
    private DoubleProperty fullEnergyProperty;
    private DoubleProperty creatureDensityProperty;

    public CentralConfig() {
        this.fullEnergyProperty = new SimpleDoubleProperty(2000);
        this.creatureDensityProperty = new SimpleDoubleProperty(0.0001);
    }

    public double getFullEnergy() {
        return fullEnergyProperty.get();
    }

    public void setFullEnergy(double startEnergy) {
    	fullEnergyProperty.set(startEnergy);
    }

    public DoubleProperty fullEnergyProperty() {
        return fullEnergyProperty;
    }

    public double getCreatureDensity() {
        return creatureDensityProperty.get();
    }

    public void setCreatureDensity(double creatureDensity) {
        creatureDensityProperty.set(creatureDensity);
    }

    public DoubleProperty creatureDensityProperty() {
        return creatureDensityProperty;
    }
}

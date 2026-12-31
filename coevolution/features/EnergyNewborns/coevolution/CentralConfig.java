package coevolution;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;

public class CentralConfig {
	private DoubleProperty newbornEnergy;
	public CentralConfig() {
	    this.newbornEnergy = new SimpleDoubleProperty(0.0);
	    addConfig("newbornEnergy", this.newbornEnergy);
	}

	public double getNewbornEnergy() {
	    return newbornEnergy.get();
	}

	public void setNewbornEnergy(double newbornEnergy) {
	    this.newbornEnergy.set(newbornEnergy);
	}

	public DoubleProperty newbornEnergyProperty() {
	    return newbornEnergy;
	}
}

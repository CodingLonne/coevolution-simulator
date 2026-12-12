package coevolution.life;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;

public class Creature {
	private DoubleProperty senseProperty;
	private void activateGenes(Genome genome) {
		original(genome);
		this.senseProperty = new SimpleDoubleProperty(genome.getSense());
		this.statistics.put("Sense", senseProperty);
	}
	
	private double getStepCost(double speed) {
		return original(speed)+getWorld().getConfig().getSenseCostPerUnit()*getSense();
	}
	
	public double getSense() {
	    return senseProperty.get();
	}

	public void setSense(double sense) {
	    senseProperty.set(sense);
	}

	public DoubleProperty senseProperty() {
	    return senseProperty;
	}
}
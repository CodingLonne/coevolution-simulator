package coevolution.life;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

public class Creature {
	private BooleanProperty huntingProperty;
	private void activateGenes(Genome genome) {
		original(genome);
		if (this.huntingProperty == null) {
			this.huntingProperty = new SimpleBooleanProperty(genome.getHunting());
		} else {
			this.huntingProperty.set(genome.getHunting());
      this.statistics.put("Hunting", huntingProperty);
		}
	}
	
	private boolean canHunt(Creature other) {
    	return original(other) && huntingProperty.get();
    }
	
	public boolean getHunting() {
	    return huntingProperty.get();
	}

	public void setHunting(boolean hunting) {
	    huntingProperty.set(hunting);
	}

	public BooleanProperty huntingProperty() {
	    return huntingProperty;
	}
}
package coevolution.life;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

public class Creature {
	private void activateGenes(Genome genome) {
		original(genome);
		this.setDisengageHuntThreshold(genome.getDisengageHunt());
	}
}
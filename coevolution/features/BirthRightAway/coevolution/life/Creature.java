package coevolution.life;

import coevolution.environment.World;
import coevolution.life.resources.Resources;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

public class Creature {
	private int lastBirthCountUp = 0;
	
	public void step() {
		original();
		this.lastBirthCountUp += 1;
		if (lastBirthCountUp > getWorld().getConfig().getBirthCooldown()) {
			birthPotentialChildren();
			this.lastBirthCountUp = 0;
		}
	}
	
	private int getLitterSize() {
		Resources resources = getRemainingResources();
		Resources neededForReproduction = Resources.neededReproductionResources(getWorld().getConfig());
		if (resources.isEnoughFor(neededForReproduction)) {
			return 1;
		} else {
			return 0;
		}
	}
}
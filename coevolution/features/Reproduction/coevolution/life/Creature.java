package coevolution.life;

import java.util.ArrayList;

import coevolution.environment.World;
import coevolution.life.resources.Resources;

public class Creature {
	private int getLitterSize() {
		Resources resources = getRemainingResources();
		Resources neededForReproduction = Resources.neededReproductionResources(getWorld().getConfig());
		int litterSize = 0;
		for (int i = 0; i < this.getWorld().getConfig().getMaxLitterSize(); i++) {
			if (resources.isEnoughFor(neededForReproduction)) {
				resources = resources.minus(neededForReproduction);
				litterSize += 1;
			} else {
				break;
			}
		}
		return litterSize;
	}
	
	// AsexualReproduction and SexualReproduction should implement:
	// private List<Creature> birthPotentialChildren() {}
}

import java.util.List;
import java.util.function.Predicate;

import coevolution.environment.Entity;

public class Perception {
	public List<Entity> getNecessities() {
		//TODO finish
		if (getOwner().getFoodEatenToday() < getWorld().getConfig().getFoodRequiredForSurvival()) {
			List<Entity> necessities = new ArrayList<Entity>(original());
			necessities.addAll(this.getSeenCreatures().stream().filter(filterNeededPrey).toList());
			return necessities;
		} else {
			return original();
		}
	}
	
	// gets all the potential prey of the owner-creature
	private Predicate<Creature> filterNeededPrey = new Predicate<Creature>() {
		@Override
		public boolean test(Creature c) {
			return owner.hunts(c) && getWorld().getConfig().getMinPreyFoodValue() + c.getFoodEatenToday() > 0;
		}
	};
}

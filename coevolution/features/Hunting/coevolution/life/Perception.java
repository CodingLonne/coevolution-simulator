package coevolution.life;

import java.util.List;
import java.util.function.Predicate;

import coevolution.environment.Entity;

public class Perception {
	public List<Entity> getDesires() {
		List<Entity> desires = new ArrayList<Entity>(original());
		desires.addAll(this.getSeenCreatures().stream().filter(filterPrey).toList());
		return desires;
	}
	
	public List<Entity> getThreats() {
		List<Entity> threats = new ArrayList<Entity>(original());
		threats.addAll(this.getSeenCreatures().stream().filter(filterHunters).toList());
		return threats;
	}
	
	// gets all the potential prey of the owner-creature
	private Predicate<Creature> filterPrey = new Predicate<Creature>() {
		@Override
		public boolean test(Creature c) {
			return owner.hunts(c);
		}
	};
	
	// gets all the potential hunters of the owner-creature
	private Predicate<Creature> filterHunters = new Predicate<Creature>() {
        @Override
        public boolean test(Creature c) {
            return c.hunts(owner);
        }
    };
    
}

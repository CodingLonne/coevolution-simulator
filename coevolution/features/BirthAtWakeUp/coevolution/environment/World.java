package coevolution.environment;

import coevolution.life.Creature;

public class World {
	private void night() {
		original();
		for (Creature creature : new ArrayList<Creature>(this.getCreatures())) {
			creature.attemptBirth();
		}
	}
}
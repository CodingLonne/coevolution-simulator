package coevolution.environment;

import coevolution.life.Creature;
import coevolution.life.Perception;

public class World {
	public Perception perceive(Creature creature) {
		Perception perception = original(creature);
		perception.addWaterPonds(getWaterPonds());
		return perception;
	}
}

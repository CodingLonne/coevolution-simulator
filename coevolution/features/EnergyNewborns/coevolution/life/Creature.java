package coevolution.life;

import java.util.ArrayList;

import coevolution.environment.World;
import coevolution.life.resources.Resources;

public class Creature {
	private Creature makeChild() {
		Creature child = original();
		child.setEnergy(getWorld().getConfig().getNewbornEnergy());
		return child;
	}
}

package coevolution.life;

import java.util.ArrayList;

import coevolution.environment.World;
import jdk.jshell.spi.ExecutionControl.NotImplementedException;

public class Creature {
	private int getLitterSize() {
		return this.getWorld().getConfig().getMaxLitterSize();
	}
	
	private void birthPotentialChildren() {
		throw new NotImplementedException("Feature Reproduction should enable either AsexualReproduction or SexualReproduction");
	}
}

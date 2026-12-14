package coevolution.life;

public class Creature {
	public void wakeUp() {
		birthPotentialChildren();
		if (getEnergy() >= getWorld().getConfig().getFullEnergy()) {
    		original();
    	}
	}
}
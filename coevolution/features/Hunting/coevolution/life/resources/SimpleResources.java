package coevolution.life.resources;

import coevolution.life.resources.Resources;

public class SimpleResources extends Resources {
	private int preyEaten;
	
	public static SimpleResources empty() {
		SimpleResources newResources = original();
		newResources.setPreyEaten(0);
		return newResources;
	}
	
	public int getPreyEaten() {
        return preyEaten;
    }

    public void setPreyEaten(int preyEaten) {
        this.preyEaten = preyEaten;
    }
}

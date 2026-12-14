package coevolution.life.resources;

import coevolution.life.resources.SimpleResources;
import coevolution.CentralConfig;

public abstract class Resources {
	
	public static SimpleResources minSurvivalResources(CentralConfig config) {
		SimpleResources resources = original(config);
		resources.setPreyEaten(0);
    	return resources;
    }

    public Resources minus(Resources other) {
    	Resources newResources = original(other);
    	newResources.setPreyEaten(this.getPreyEaten()-other.getPreyEaten());
        return newResources;
    }

    public boolean isEnoughFor(Resources other) {
        return original(other) && this.getPreyEaten() >= other.getPreyEaten();
    }
    
    abstract int getPreyEaten();
    abstract void setPreyEaten(int preyEaten);
}

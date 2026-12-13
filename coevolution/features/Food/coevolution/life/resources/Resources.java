package coevolution.life.resources;

import coevolution.life.resources.SimpleResources;
import coevolution.CentralConfig;

public abstract class Resources {
	
	public static SimpleResources minSurvivalResources(CentralConfig config) {
		SimpleResources resources = original(config);
		resources.setFood(config.getFoodRequiredForSurvival());
    	return resources;
    }

    public Resources minus(Resources other) {
    	Resources newResources = original(other);
    	newResources.setFood(this.getFood()-other.getFood());
        return newResources;
    }

    public boolean isEnoughFor(Resources other) {
        return original(other) && this.getFood() >= other.getFood();
    }
    
    abstract int getFood();
    abstract void setFood(int food);
}

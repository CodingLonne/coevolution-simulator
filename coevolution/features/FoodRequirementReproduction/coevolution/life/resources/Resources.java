package coevolution.life.resources;

import coevolution.CentralConfig;
import coevolution.life.resources.SimpleResources;

public abstract class Resources {
	public static SimpleResources neededReproductionResources(CentralConfig config) {
		SimpleResources resources = original();
		resources.setFood(config.getFoodRequiredPerReproduction());
    	return resources;
    }
}

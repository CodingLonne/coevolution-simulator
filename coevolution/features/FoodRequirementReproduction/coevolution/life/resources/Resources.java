package coevolution.life.resources;

import coevolution.CentralConfig;

public abstract class Resources {
	public static SimpleResources neededReproductionResources(CentralConfig config) {
		SimpleResources resources = original(config);
		resources.setFood(config.getFoodRequiredPerReproduction());
    	return resources;
    }
}

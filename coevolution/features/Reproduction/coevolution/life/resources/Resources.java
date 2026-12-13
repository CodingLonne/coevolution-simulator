package coevolution.life.resources;

import coevolution.life.resources.SimpleResources;

public abstract class Resources {
	public static SimpleResources neededReproductionResources(CentralConfig config) {
    	return SimpleResources.empty();
    }
}

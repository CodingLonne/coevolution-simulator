package coevolution.life.resources;

import coevolution.CentralConfig;

public abstract class Resources {
	public static SimpleResources minSurvivalResources(CentralConfig config) {
    	return SimpleResources.empty();
    }
}

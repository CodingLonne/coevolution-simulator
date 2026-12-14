package coevolution.life.resources;

import coevolution.life.resources.SimpleResources;

public abstract class Resources {
	public static SimpleResources minSurvivalResources(CentralConfig config) {
    	return SimpleResources.empty();
    }
}

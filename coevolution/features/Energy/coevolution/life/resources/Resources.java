package coevolution.life.resources;

import coevolution.life.resources.SimpleResources;
import coevolution.CentralConfig;

public abstract class Resources {
	public static SimpleResources minSurvivalResources(CentralConfig config) {
    	return new SimpleResources();
    }
}

package coevolution.life.resources;

import coevolution.life.resources.Resources;

public class LiveResources extends Resources {
	public static LiveResources empty() {
		return new LiveResources();
	}
	
    public void subtract(Resources resources) {}
}

package coevolution.life.resources;

import coevolution.life.resources.SimpleResources;
import coevolution.life.resources.Resources;


public abstract class Resources {

    public Resources minus(Resources resources) {
        return new SimpleResources();
    }

    public boolean isEnoughFor(Resources other) {
        return true;
    }
}

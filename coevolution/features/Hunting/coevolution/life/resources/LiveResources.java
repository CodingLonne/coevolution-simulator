package coevolution.life.resources;

import coevolution.life.resources.Resources;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class LiveResources extends Resources {
	private IntegerProperty preyEatenProperty = new SimpleIntegerProperty(0);
	
	public static LiveResources empty() {
		LiveResources resources = original();
		resources.setPreyEaten(0);
		return resources;
	}
	
    public void subtract(Resources resources) {
    	original(resources);
    	this.setPreyEaten(this.getPreyEaten()-resources.getPreyEaten());
    }
    
    public int getPreyEaten() {
        return preyEatenProperty.get();
    }
    
    public void increasePreyEaten(int extraPreyEaten) {
    	preyEatenProperty.set(preyEatenProperty.get() + extraPreyEaten);
    }

    public void setPreyEaten(int preyEaten) {
        preyEatenProperty.set(preyEaten);
    }

    public IntegerProperty preyEatenProperty() {
        return preyEatenProperty;
    }
}

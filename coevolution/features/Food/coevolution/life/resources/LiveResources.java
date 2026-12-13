package coevolution.life.resources;

import coevolution.life.resources.Resources;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class LiveResources extends Resources {
	private IntegerProperty foodProperty = new SimpleIntegerProperty(0);
	
	public static LiveResources empty() {
		LiveResources resources = original();
		resources.setFood(0);
		return resources;
	}
	
    public void subtract(Resources resources) {
    	original(resources);
    	this.setFood(this.getFood()-resources.getFood());
    }
    
    public int getFood() {
        return foodProperty.get();
    }
    
    public void increaseFood(int extraFood) {
    	foodProperty.set(foodProperty.get() + extraFood);
    }

    public void setFood(int food) {
        foodProperty.set(food);
    }

    public IntegerProperty foodProperty() {
        return foodProperty;
    }
}

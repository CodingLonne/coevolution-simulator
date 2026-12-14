package coevolution.life;

import coevolution.environment.Food;
import coevolution.environment.World;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import java.util.ArrayList;
import java.util.List;
import java.lang.Math;

public class Creature {
	public void step() {
		eatTouchingFood();
		original();
	}

	// eat every piece of food this creature is currently overlapping
	private void eatTouchingFood() {
		// collect first, remove after: removing from a list while looping over it throws an exception
		List<Food> eaten = new ArrayList<Food>();
		for (Food food : getWorld().getFoods()) {
			if (this.touches(food)) {
				eaten.add(food);
			}
		}
		for (Food food : eaten) {
			eat(food);
		}
	}

	public void eat(Food food) {
		setEnergy(getEnergy() + food.getEnergy());
		getWorld().removeFood(food);
		getResources().increaseFood(1);
	}
	
	public int getFoodEatenToday() {
		return getResources().getFood();
	}
	
	public void setFoodEatenToday(int foodEaten) {
		getResources().setFood(foodEaten);
	}
}

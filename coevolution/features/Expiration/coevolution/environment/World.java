package coevolution.environment;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class World {
    public void spawnFood() {
        double[] p = getRandomFoodPosition();
        int exp = randomFoodExpirationTime();
        
        foods.add(new Food(this, p[0], p[1], getConfig().getFoodEnergyValue(), exp));
    }
    
    public void step() {
    	original();
    	List<Food> expiredFoods = new ArrayList<Food>();
        for (Food food : foods){
        	food.setExpirationTime(food.getExpirationTime() - 1);
        	if (food.getExpirationTime() <= 0) { expiredFoods.add(food); }
        }
        for (Food food : expiredFoods) {
        	removeFood(food);
        }
    }
    
    private int randomFoodExpirationTime() {
    	int min = this.getConfig().getMinFoodExpirationTime();
    	int max = this.getConfig().getMaxFoodExpirationTime();
    	
    	Random r = new Random();
    	return r.nextInt(max-min) + min;    	
    }
}
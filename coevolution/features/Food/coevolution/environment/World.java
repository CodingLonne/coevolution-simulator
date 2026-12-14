package coevolution.environment;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import coevolution.life.Creature;
import coevolution.life.Perception;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class World {
    private final ObservableList<Food> foods = FXCollections.observableArrayList();

    public ObservableList<Food> getFoods() { return foods; }

    public double[] getRandomFoodPosition() {
        return getRandomPosition();
    }

    public void spawnFood() {
        double[] p = getRandomFoodPosition();
        foods.add(new Food(this, p[0], p[1], getConfig().getFoodEnergyValue()));
    }

    public void removeFood(Food food) {
        foods.remove(food);
    }

    public void step() {
        original();
        if (foods.size() < this.getConfig().getMaxFoodSpawned() && Math.random() < this.getConfig().getFoodSpawnChancePerTick()) { spawnFood(); }
    }
    
    public Perception perceive(Creature creature) {
		Perception perception = original(creature);
		perception.addFoods(foods);
		return perception;
	}
}
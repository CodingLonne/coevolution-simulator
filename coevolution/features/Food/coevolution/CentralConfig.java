package coevolution;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class CentralConfig {
    private IntegerProperty foodEnergyValue;
    private IntegerProperty foodRequiredForSurvival;
    private DoubleProperty foodSpawnChancePerTick;
    private IntegerProperty maxFoodSpawned;
    private DoubleProperty defaultFoodRadius;

    public CentralConfig() {
        this.foodEnergyValue = new SimpleIntegerProperty(100);
        this.foodRequiredForSurvival = new SimpleIntegerProperty(1);
        this.foodSpawnChancePerTick = new SimpleDoubleProperty(0.03);
        this.maxFoodSpawned = new SimpleIntegerProperty(50);
        this.defaultFoodRadius = new SimpleDoubleProperty(4);
        addConfig("foodEnergyValue", this.foodEnergyValue);
        addConfig("foodRequiredForSurvival", this.foodRequiredForSurvival);
        addConfig("foodSpawnChancePerTick", this.foodSpawnChancePerTick);
        addConfig("maxFoodSpawned", this.maxFoodSpawned);
        addConfig("defaultFoodRadius", this.defaultFoodRadius);
    }

    public int getFoodEnergyValue() {
        return foodEnergyValue.get();
    }

    public void setFoodEnergyValue(int foodEnergyValue) {
        this.foodEnergyValue.set(foodEnergyValue);
    }

    public IntegerProperty foodEnergyValueProperty() {
        return foodEnergyValue;
    }
    
    public int getFoodRequiredForSurvival() {
        return foodRequiredForSurvival.get();
    }

    public void setFoodRequiredForSurvival(int foodRequiredForSurvival) {
        this.foodRequiredForSurvival.set(foodRequiredForSurvival);
    }

    public IntegerProperty foodRequiredForSurvivalProperty() {
        return foodRequiredForSurvival;
    }

    public double getFoodSpawnChancePerTick() {
        return foodSpawnChancePerTick.get();
    }

    public void setFoodSpawnChancePerTick(double foodSpawnChancePerTick) {
        this.foodSpawnChancePerTick.set(foodSpawnChancePerTick);
    }

    public DoubleProperty foodSpawnChancePerTickProperty() {
        return foodSpawnChancePerTick;
    }

    public int getMaxFoodSpawned() {
        return maxFoodSpawned.get();
    }

    public void setMaxFoodSpawned(int maxFoodSpawned) {
        this.maxFoodSpawned.set(maxFoodSpawned);
    }

    public IntegerProperty maxFoodSpawnedProperty() {
        return maxFoodSpawned;
    }
    
	public double getDefaultFoodRadius() {
		return defaultFoodRadius.get();
	}

	public void setDefaultFoodRadius(double defaultFoodRadius) {
		this.defaultFoodRadius.set(defaultFoodRadius);
	}

	public DoubleProperty defaultFoodRadiusProperty() {
		return defaultFoodRadius;
	}
}

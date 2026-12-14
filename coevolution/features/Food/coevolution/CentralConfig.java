import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class CentralConfig {
    private IntegerProperty foodEnergyValueProperty;
    private IntegerProperty foodRequiredForSurvivalProperty;
    private DoubleProperty foodSpawnChancePerTickProperty;
    private IntegerProperty maxFoodSpawnedProperty;
    private DoubleProperty defaultFoodRadiusProperty;

    public CentralConfig() {
        this.foodEnergyValueProperty = new SimpleIntegerProperty(100);
        this.foodRequiredForSurvivalProperty = new SimpleIntegerProperty(1);
        this.foodSpawnChancePerTickProperty = new SimpleDoubleProperty(0.03);
        this.maxFoodSpawnedProperty = new SimpleIntegerProperty(50);
        this.defaultFoodRadiusProperty = new SimpleDoubleProperty(4);
    }

    public int getFoodEnergyValue() {
        return foodEnergyValueProperty.get();
    }

    public void setFoodEnergyValue(int foodEnergyValue) {
        foodEnergyValueProperty.set(foodEnergyValue);
    }

    public IntegerProperty foodEnergyValueProperty() {
        return foodEnergyValueProperty;
    }
    
    public int getFoodRequiredForSurvival() {
        return foodRequiredForSurvivalProperty.get();
    }

    public void setFoodRequiredForSurvival(int foodRequiredForSurvival) {
        foodRequiredForSurvivalProperty.set(foodRequiredForSurvival);
    }

    public IntegerProperty foodRequiredForSurvivalProperty() {
        return foodRequiredForSurvivalProperty;
    }

    public double getFoodSpawnChancePerTick() {
        return foodSpawnChancePerTickProperty.get();
    }

    public void setFoodSpawnChancePerTick(double foodSpawnChancePerTick) {
        foodSpawnChancePerTickProperty.set(foodSpawnChancePerTick);
    }

    public DoubleProperty foodSpawnChancePerTickProperty() {
        return foodSpawnChancePerTickProperty;
    }

    public int getMaxFoodSpawned() {
        return maxFoodSpawnedProperty.get();
    }

    public void setMaxFoodSpawned(int maxFoodSpawned) {
        maxFoodSpawnedProperty.set(maxFoodSpawned);
    }

    public IntegerProperty maxFoodSpawnedProperty() {
        return maxFoodSpawnedProperty;
    }
    
	public double getDefaultFoodRadius() {
		return defaultFoodRadiusProperty.get();
	}

	public void setDefaultFoodRadius(double defaultFoodRadius) {
		defaultFoodRadiusProperty.set(defaultFoodRadius);
	}

	public DoubleProperty defaultFoodRadiusProperty() {
		return defaultFoodRadiusProperty;
	}
}

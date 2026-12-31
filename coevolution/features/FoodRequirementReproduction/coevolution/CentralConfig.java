package coevolution;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class CentralConfig {
    private IntegerProperty foodRequiredPerReproduction;

    public CentralConfig() {
        this.foodRequiredPerReproduction = new SimpleIntegerProperty(1);
        addConfig("foodRequiredPerReproduction", this.foodRequiredPerReproduction);
    }

    public int getFoodRequiredPerReproduction() {
        return foodRequiredPerReproduction.get();
    }

    public void setFoodRequiredPerReproduction(int foodRequiredPerReproduction) {
        this.foodRequiredPerReproduction.set(foodRequiredPerReproduction);
    }

    public IntegerProperty foodRequiredPerReproductionProperty() {
        return foodRequiredPerReproduction;
    }
}

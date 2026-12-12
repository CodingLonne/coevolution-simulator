package coevolution.environment;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class Food {

    private IntegerProperty expirationTimeProperty = new SimpleIntegerProperty();
    
    public Food(World world, double x, double y, double energy, int expirationTime) {
    	this(world, x, y, energy);
        expirationTimeProperty.set(expirationTime);
    }
    public int getExpirationTime() { return expirationTimeProperty.get(); }
    public void setExpirationTime(int newExpirationTime) { expirationTimeProperty.set(newExpirationTime); }
    public IntegerProperty expirationTimeProperty() { return expirationTimeProperty; }
}
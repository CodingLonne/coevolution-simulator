package coevolution;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;

public class CentralConfig {
    // for the square this is half the side length (same scale as the circle's radius)
    private DoubleProperty worldSize;
    
    public CentralConfig() {
    	this.worldSize = new SimpleDoubleProperty(500);
        addConfig("worldSize", this.worldSize);
    }

    public double getWorldSize() {
    	return worldSize.get(); 
    }
    
    public void setWorldSize(double worldSize) { 
    	this.worldSize.set(worldSize); 
    }
    
    public DoubleProperty worldSizeProperty() { 
    	return worldSize; 
    }
}
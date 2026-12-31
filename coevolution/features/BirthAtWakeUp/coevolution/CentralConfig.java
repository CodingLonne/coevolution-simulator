package coevolution;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class CentralConfig {
    private IntegerProperty maxLitterSize;
    public CentralConfig() {
    	this.maxLitterSize = new SimpleIntegerProperty(1);
        addConfig("maxLitterSize", this.maxLitterSize);
    }
    
    public int getMaxLitterSize() {
    	return maxLitterSize.get();
    }
    
    public void setMaxLitterSize(int maxLitterSize) {
    	this.maxLitterSize.set(maxLitterSize);
    }
    
    public IntegerProperty maxLitterSizeProperty() {
    	return maxLitterSize;
    }
}

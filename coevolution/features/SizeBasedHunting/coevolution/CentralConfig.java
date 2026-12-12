package coevolution;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;

public class CentralConfig {
	private DoubleProperty maxPreySizeProperty;
	public CentralConfig() {
	    this.maxPreySizeProperty = new SimpleDoubleProperty(0.9);
	}

	public double getMaxPreySize() {
	    return maxPreySizeProperty.get();
	}

	public void setMaxPreySize(double maxPreySize) {
	    maxPreySizeProperty.set(maxPreySize);
	}

	public DoubleProperty maxPreySizeProperty() {
	    return maxPreySizeProperty;
	}
}

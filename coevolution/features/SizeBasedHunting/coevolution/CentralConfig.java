package coevolution;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;

public class CentralConfig {
	private DoubleProperty maxPreySize;
	public CentralConfig() {
	    this.maxPreySize = new SimpleDoubleProperty(0.8);
	}

	public double getMaxPreySize() {
	    return maxPreySize.get();
	}

	public void setMaxPreySize(double maxPreySize) {
	    this.maxPreySize.set(maxPreySize);
	}

	public DoubleProperty maxPreySizeProperty() {
	    return maxPreySize;
	}
}

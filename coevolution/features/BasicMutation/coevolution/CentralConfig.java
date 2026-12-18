package coevolution;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;

public class CentralConfig {
	private DoubleProperty maxContinuousMutation;
	
	public CentralConfig() {
	    this.maxContinuousMutation = new SimpleDoubleProperty(0.1);
		addConfig("maxContinuousMutation", this.maxContinuousMutation);
	}

	public double getMaxContinuousMutation() {
	    return maxContinuousMutation.get();
	}

	public void setMaxContinuousMutation(double maxContinuousMutation) {
	    this.maxContinuousMutation.set(maxContinuousMutation);
	}

	public DoubleProperty maxContinuousMutationProperty() {
	    return maxContinuousMutation;
	}
}

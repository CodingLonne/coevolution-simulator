package coevolution;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;

public class CentralConfig {
	private DoubleProperty standardDeviationMutation;
	public CentralConfig() {
	    this.standardDeviationMutation = new SimpleDoubleProperty(0.1);
		addConfig("standardDeviationMutation", this.standardDeviationMutation);
	}

	public double getStandardDeviationMutation() {
	    return standardDeviationMutation.get();
	}

	public void setStandardDeviationMutation(double standardDeviationMutation) {
	    this.standardDeviationMutation.set(standardDeviationMutation);
	}

	public DoubleProperty standardDeviationMutationProperty() {
	    return standardDeviationMutation;
	}
}

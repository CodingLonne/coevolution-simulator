package coevolution;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;

public class CentralConfig {
	private DoubleProperty standardDeviationMutationProperty;
	public CentralConfig() {
	    this.standardDeviationMutationProperty = new SimpleDoubleProperty(0.1);
	}

	public double getStandardDeviationMutation() {
	    return standardDeviationMutationProperty.get();
	}

	public void setStandardDeviationMutation(double standardDeviationMutation) {
	    standardDeviationMutationProperty.set(standardDeviationMutation);
	}

	public DoubleProperty standardDeviationMutationProperty() {
	    return standardDeviationMutationProperty;
	}
}

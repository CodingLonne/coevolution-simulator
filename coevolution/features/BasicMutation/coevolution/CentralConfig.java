package coevolution;

public class CentralConfig {
	private DoubleProperty maxContinuousMutation;
	
	public CentralConfig() {
	    this.maxContinuousMutation = new SimpleDoubleProperty(0.1);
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

package coevolution.life.genetics;

import java.util.Random;

public class Genome {
	private double mutateContinuousGene(double original) {
		double offset = getRandom().nextDouble() * getConfig().getMaxContinuousMutation();
		if (getRandom().nextBoolean()) {
			return original * (1 + offset);
		} else {
			return original * (1 - offset);
		}
	}
	
	private double mutatePositiveContinuousGene(double original) {
		double multiplier = 1 + getRandom().nextDouble() * getConfig().getMaxContinuousMutation();
		if (getRandom().nextBoolean()) {
			return original * multiplier;
		} else {
			return original / multiplier;
		}
	}
}
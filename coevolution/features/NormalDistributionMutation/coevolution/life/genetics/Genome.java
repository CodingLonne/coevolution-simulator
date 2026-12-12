package coevolution.life.genetics;

import java.util.Random;

public class Genome {
	private double mutateContinuousGene(double original) {
		double multiplier = 1 + getRandom().nextGaussian() * getConfig().getStandardDeviationMutation();
		return original * multiplier;
	}
	
	private double mutatePositiveContinuousGene(double original) {
		double offset = getRandom().nextGaussian() * getConfig().getStandardDeviationMutation();
		if (offset > 0) {
			return original * (1 + offset);
		} else {
			return original / (1 - offset);
		}
	}
}
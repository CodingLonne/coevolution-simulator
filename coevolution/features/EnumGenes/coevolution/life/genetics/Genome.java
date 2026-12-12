package coevolution.life.genetics;

import java.util.Random;
import java.util.List;
import java.util.ArrayList;

public class Genome {
	private <T> T mutateEnumGene(T original, List<T> options) {
		if (getRandom().nextDouble() < getConfig().getEnumMutationChance()) {
			List<T> remainingOptions = new ArrayList<T>(options);
			remainingOptions.remove(original);
			return remainingOptions.get(getRandom().nextInt(remainingOptions.size()));
		} else {
			return original;
		}
	}	
}
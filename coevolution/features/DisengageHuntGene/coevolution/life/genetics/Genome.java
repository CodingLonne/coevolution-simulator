package coevolution.life.genetics;

import java.util.List;

public class Genome {
	private double disengageHuntThreshold;
	public Genome(CentralConfig config) {
		this.disengageHuntThreshold = 0;
	}
	
	public Genome clone() {
		Genome genome = original();
		genome.setDisengageHunt(disengageHuntThreshold);
		return genome;
	}
	
	public Genome getMutatedClone() {
		Genome genome = original();
		genome.setDisengageHunt(this.mutateContinuousGene(disengageHuntThreshold));
		return genome;
	}
	
	public double getDisengageHunt() {
		return disengageHuntThreshold;
	}
	
	public void setDisengageHunt(double disengageHuntThreshold) {
		this.disengageHuntThreshold = disengageHuntThreshold;
	}
}
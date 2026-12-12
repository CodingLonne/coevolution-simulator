package coevolution.life.genetics;

public class Genome {
	private double sense;
	public Genome(CentralConfig config) {
		this.sense = config.getDefaultSense();
	}
	
	public Genome clone() {
		Genome genome = original();
		genome.setSense(sense);
		return genome;
	}
	
	public Genome getMutatedClone() {
		Genome genome = original();
		genome.setSense(this.mutatePositiveContinuousGene(sense));
		return genome;
	}
	
	public double getSense() {
		return sense;
	}
	
	public void setSense(double sense) {
		this.sense = sense;
	}
}
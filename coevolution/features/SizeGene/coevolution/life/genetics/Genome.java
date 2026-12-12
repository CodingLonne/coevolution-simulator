package coevolution.life.genetics;

public class Genome {
	private double size;
	public Genome(CentralConfig config) {
		this.size = config.getDefaultRadius();
	}
	
	public Genome clone() {
		Genome genome = original();
		genome.setSize(size);
		return genome;
	}
	
	public Genome getMutatedClone() {
		Genome genome = original();
		genome.setSize(this.mutatePositiveContinuousGene(size));
		return genome;
	}
	
	public double getSize() {
		return size;
	}
	
	public void setSize(double size) {
		this.size = size;
	}
}
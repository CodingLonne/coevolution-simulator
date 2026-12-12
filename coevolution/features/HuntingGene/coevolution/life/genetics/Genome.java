package coevolution.life.genetics;

import java.util.List;
import java.lang.Boolean;

public class Genome {
	private boolean hunting;
	public Genome(CentralConfig config) {
		this.hunting = false;
	}
	
	public Genome clone() {
		Genome genome = original();
		genome.setHunting(hunting);
		return genome;
	}
	
	public Genome getMutatedClone() {
		Genome genome = original();
		genome.setHunting(this.mutateEnumGene(Boolean.valueOf(hunting), List.of(true, false)));
		return genome;
	}
	
	public boolean getHunting() {
		return hunting;
	}
	
	public void setHunting(boolean hunting) {
		this.hunting = hunting;
	}
}
package coevolution.life;

public class Creature {
	private void activateGenes(Genome genome) {
		original(genome);
		this.setRadius(genome.getSize());
		this.statistics.put("Size", new SimpleDoubleProperty(genome.getSize()));
	}
}
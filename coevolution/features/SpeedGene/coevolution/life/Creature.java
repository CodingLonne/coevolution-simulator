package coevolution.life;

public class Creature {
	private void activateGenes(Genome genome) {
		original(genome);
		this.setSpeed(genome.getSpeed());
		this.statistics.put("Speed", speedProperty);
	}
}
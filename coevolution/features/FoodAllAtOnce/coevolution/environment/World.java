package coevolution.environment;

public class World {

	private void night() {
		original();
		spawnAllFood();
	}
	
	public void spawnAllFood() {
		for (int i=0; i < config.getMaxFoodSpawned(); i++) {
			spawnFood();
		}
	}
}


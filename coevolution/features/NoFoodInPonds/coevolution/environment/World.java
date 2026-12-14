package coevolution.environment;

public class World {
	private static final int MAX_FOOD_PLACEMENT_ATTEMPTS = 1000;
	
	public double[] getRandomFoodPosition() {
		double[] p = original();
		for (int attempt = 1; attempt < MAX_FOOD_PLACEMENT_ATTEMPTS && isInWaterPond(p); attempt++) {
			p = original();
		}
		return p;
	}
	
	private boolean isInWaterPond(double[] p) {
		for (WaterPond pond : getWaterPonds()) {
			if (pond.distanceToCoords(p[0], p[1]) <= pond.getRadius() + config.getDefaultFoodRadius()) {
				return true;
			}
		}
		return false;
	}
}

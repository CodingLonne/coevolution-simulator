package coevolution.environment;

import coevolution.CentralConfig;
import java.util.ArrayList;
import java.util.List;

public class World {
	// how many random spots to try per pond before giving up
	private static final int MAX_WATER_POND_PLACEMENT_ATTEMPTS = 1000;
	
	private final List<WaterPond> waterPonds = new ArrayList<WaterPond>();
	
	public World(CentralConfig config) {
		for (int i = 0; i < config.getWaterPondCount(); i++) {
			placeWaterPond();
		}
	}
	
	public List<WaterPond> getWaterPonds() {
		return waterPonds;
	}
	
	private void placeWaterPond() {
		for (int attempt = 0; attempt < MAX_WATER_POND_PLACEMENT_ATTEMPTS; attempt++) {
			double[] p = getRandomPosition();
			WaterPond pond = new WaterPond(this, p[0], p[1]);
			if (isFreeForStructure(pond)) {
				waterPonds.add(pond);
				return;
			}
		}
		System.err.println("No free spot found for a water pond, placing one fewer");
	}
}

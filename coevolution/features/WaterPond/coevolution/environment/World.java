package coevolution.environment;

import coevolution.CentralConfig;
import java.util.ArrayList;
import java.util.List;

public class World {
	// how many random spots to try per pond before giving up
	private static final int MAX_WATER_POND_PLACEMENT_ATTEMPTS = 1000;
	
	private final List<WaterPond> waterPonds = new ArrayList<WaterPond>();
	
	public World(CentralConfig config) {
		placeWaterPonds(config.getWaterPondCount());
		config.waterPondCountProperty().addListener(new ChangeListener<Number>() {
			@Override
			public void changed(ObservableValue<? extends Number> observable, Number oldValue, Number newValue) {
				int oldCount = oldValue.intValue();
				int newCount = newValue.intValue();
				if (oldCount > newCount) {
					removeWaterPonds(oldCount-newCount);
				} else if (newCount > oldCount) {
					placeWaterPonds(newCount-oldCount);
				}
			}
		});
	}
	
	public List<WaterPond> getWaterPonds() {
		return waterPonds;
	}
	
	public void placeWaterPonds(int count) {
		for (int i = 0; i < count; i++) {
			placeWaterPond();
		}
	}
	
	public void removeWaterPonds(int count) {
		for (int i = 0; i < count; i++) {
			if (!waterPonds.isEmpty()) {
				waterPonds.remove(0);
			}
		}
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

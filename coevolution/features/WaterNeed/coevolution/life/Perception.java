package coevolution.life;

import coevolution.environment.Entity;
import coevolution.environment.WaterPond;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class Perception {
	private ArrayList<WaterPond> seenWaterPonds = new ArrayList<WaterPond>();
	
	public void addWaterPonds(List<WaterPond> ponds) {
		this.seenWaterPonds.addAll(filterPerceivedWaterPonds(ponds.stream()).toList());
	}
	
	private Stream<WaterPond> filterPerceivedWaterPonds(Stream<WaterPond> pondStream) {
		return filterPerceivedAnythings(pondStream);
	}
	
	public List<Entity> getNecessities() {
		List<Entity> necessities = original();
		if (getOwner().isThirsty()) {
			necessities.addAll(seenWaterPonds);
		}
		return necessities;
	}
}

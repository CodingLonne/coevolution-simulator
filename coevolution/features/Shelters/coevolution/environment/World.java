package coevolution.environment;

import coevolution.CentralConfig;

import java.util.ArrayList;
import java.util.List;

public class World {
	private final List<Shelter> shelters = new ArrayList<Shelter>();
	
	public World(CentralConfig config) {
		for (int i = 0; i < config.getShelterCount(); i++) {
			double[] p = getRandomPosition();
			createShelterAt(p[0], p[1], config.getShelterCapacity());
		}
	}
	
	public List<Shelter> getShelters() {
		return shelters;
	}
	
	public void createShelterAt(double x, double y, int capacity) {
		shelters.add(new Shelter(this, x, y, capacity));
	}
	
	public boolean isFreeForStructure(Structure candidate) {
		if (!original(candidate)) {
			return false;
		}
		for (Shelter shelter : shelters) {
			if (shelter.distanceToBorder(candidate) < candidate.getRadius()) {
				return false;
			}
		}
		return true;
	}
	
	public Shelter getClosestShelter(Entity entity) {
		Shelter closestShelter = null;
		double leastDistance = Double.MAX_VALUE;
		for (Shelter shelter : shelters) {
			if (!shelter.hasRoom()) {
				continue;
			}
			double distance = shelter.distanceToBorder(entity);
			if (distance < leastDistance) {
				closestShelter = shelter;
				leastDistance = distance;
			}
		}
		return closestShelter;
	}
}

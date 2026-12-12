package coevolution.environment;

import coevolution.CentralConfig;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class World {
	private final ObservableList<Shelter> shelters = FXCollections.observableArrayList();
	
	public World(CentralConfig config) {
		for (int i = 0; i < config.getShelterCount(); i++) {
			double[] p = getRandomPosition();
			createShelterAt(p[0], p[1], config.getShelterCapacity());
		}
	}
	
	public ObservableList<Shelter> getShelters() {
		return shelters;
	}
	
	public Shelter createShelterAt(double x, double y, int capacity) {
		Shelter shelter = new Shelter(this, x, y, capacity);
		shelters.add(shelter);
		return shelter;
	}
	
	public void removeShelter(Shelter shelter) {
		shelters.remove(shelter);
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

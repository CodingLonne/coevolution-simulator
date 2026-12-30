package coevolution.environment;

import coevolution.CentralConfig;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import java.util.ArrayList;
import java.util.List;

public class World {
	private final List<Shelter> shelters = new ArrayList<Shelter>();
	
	public World(CentralConfig config) {
		spawnShelters(config.getShelterCount());
		config.shelterCountProperty().addListener(new ChangeListener<Number>() {
			@Override
			public void changed(ObservableValue<? extends Number> observable, Number oldValue, Number newValue) {
				int oldCount = oldValue.intValue();
				int newCount = newValue.intValue();
				if (oldCount > newCount) {
					despawnShelters(oldCount-newCount);
				} else if (newCount > oldCount) {
					spawnShelters(newCount-oldCount);
				}
			}
		});
	}
	
	public void spawnShelters(int count) {
		for (int i = 0; i < count; i++) {
			double[] p = getRandomPosition();
			createShelterAt(p[0], p[1]);
		}
	}
	
	public void despawnShelters(int count) {
		for (int i = 0; i < count; i++) {
			if (!shelters.isEmpty()) {
				shelters.remove(0);
			}
		}
	}
	
	public List<Shelter> getShelters() {
		return shelters;
	}
	
	public void createShelterAt(double x, double y) {
		shelters.add(new Shelter(this, x, y));
	}
	
	public void removeShelter(Shelter shelter) {
		shelters.remove(shelter);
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

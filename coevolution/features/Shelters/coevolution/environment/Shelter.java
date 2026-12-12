package coevolution.environment;

import coevolution.life.Creature;
import java.util.ArrayList;
import java.util.List;

public class Shelter extends Structure {
	private final int capacity;
	private final List<Creature> creatures = new ArrayList<Creature>();
	
	public Shelter(World world, double x, double y, int capacity) {
		super(world, x, y, world.getConfig().getDefaultShelterRadius());
		this.capacity = capacity;
	}
	
	public boolean addCreature(Creature creature) {
		if (creatures.contains(creature)) {
			return true;
		}
		if (!hasRoom()) {
			return false;
		}
		creatures.add(creature);
		return true;
	}
	
	public void removeCreature(Creature creature) {
		creatures.remove(creature);
	}
	
	public boolean hasRoom() {
		return creatures.size() < capacity;
	}
	
	public boolean isInShelter(Creature creature) {
		return creatures.contains(creature);
	}
	
	public boolean contains(Entity entity) {
		return Math.abs(entity.getX() - getX()) <= getRadius()
			&& Math.abs(entity.getY() - getY()) <= getRadius();
	}
	
	public double distanceToBorder(Entity entity) {
		double dx = Math.max(0, Math.abs(entity.getX() - getX()) - getRadius());
		double dy = Math.max(0, Math.abs(entity.getY() - getY()) - getRadius());
		return Math.sqrt(dx*dx + dy*dy);
	}
	
	public int getCapacity() {
		return capacity;
	}
	
	public List<Creature> getCreatures() {
		return creatures;
	}
}

package coevolution.environment;

import coevolution.CentralConfig;
import coevolution.life.Creature;
import coevolution.life.Perception;
import java.util.ArrayList;
import java.util.List;

public class World {
	private static int nextID;
	public interface WorldListener {
		void spawnCreature(Creature creature);
		void despawnCreature(Creature creature);
	}
	
	
	private CentralConfig config;
	private List<Creature> creatures = new ArrayList<Creature>();
	
	private List<WorldListener> listeners = new ArrayList<WorldListener>();
	
	public World(CentralConfig config) {
		this.config = config;
		
	}
	
	public void step() {
		for (Creature creature : new ArrayList<Creature>(creatures)) {
			creature.step();
		}
	}
	
	public Perception perceive(Creature creature) {
		Perception perception = new Perception(creature, this);
		perception.addCreatures(creatures);
		return perception;
	}
	
	public Creature spawnCreatureAt(double x, double y, double lookingAt) {
		Creature creature = new Creature(this, x, y, lookingAt);
		creatures.add(creature);
		for (WorldListener listener : listeners) {
			listener.spawnCreature(creature);
		}
		return creature;
	}
	
	public void despawnCreature(Creature creature) {
		creatures.remove(creature);
		for (WorldListener listener : listeners) {
			listener.despawnCreature(creature);
		}
	}
	
	public List<Creature> getCreatures() {
		return creatures;
	}
	
	public boolean isInWorld(Entity entity) {
    	throw new NotImplementedException("Feature Worldshape is circle or square should be enabled");
    }
	
	public boolean isInWorld(double coordX, double coordY) {
		throw new NotImplementedException("Feature Worldshape is circle or square should be enabled");
	}
    
    public double getDirectionToEdge(Entity entity) {
    	throw new NotImplementedException("Feature Worldshape is circle or square should be enabled");
    }
    
    public double getDirectionToCenter(Entity entity) {
    	throw new NotImplementedException("Feature Worldshape is circle or square should be enabled");
    }
	
	//listener handler
	public void addListener(WorldListener listener) {
		listeners.add(listener);
	}
	
	public void removeListener(WorldListener listener) {
		listeners.remove(listener);
	}
	
	public CentralConfig getConfig() {
		return config;
	}
	
	public int claimNextId() {
		int claimedId = nextID;
		nextID += 1;
		return claimedId;
	}
	
}

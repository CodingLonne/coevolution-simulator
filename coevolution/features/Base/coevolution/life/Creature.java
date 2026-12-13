package coevolution.life;

import coevolution.environment.Entity;
import coevolution.environment.World;
import coevolution.life.resources.LiveResources;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;

public class Creature extends MoveableEntity {
	private DoubleProperty speedProperty;
	private LiveResources resources;
	
    public Creature(World world, double x, double y, double lookingAt) {
    	super(world, x, y, world.getConfig().getDefaultRadius(), lookingAt);
    	this.speedProperty = new SimpleDoubleProperty(world.getConfig().getDefaultSpeed());
    	this.resources = LiveResources.empty();
    }
    
    public void step() {
    	// look around
    	Perception perception = getWorld().perceive(this);
    	// if necessity -> go there (necessities are reserved for when survival is at stake)
    	Entity closestNecessity = perception.getClosestNecessity();
    	if (closestNecessity != null) {
    		reactNecessity(closestNecessity);
    		return;
    	}
    	// if threat -> run
    	Entity closestThreat = perception.getClosestThreat();
    	if (closestThreat != null) {
    		reactThreat(closestThreat);
    		return;
    	}
    	// if desire -> walk towards
    	Entity closestDesire = perception.getClosestDesire();
    	if (closestDesire != null) {
    		reactDesire(closestDesire);
    		return;
    	}
    	// else wander
    	wander();
    }
    
    private void reactNecessity(Entity necessity) {
    	this.moveToEntity(necessity, getSpeed());
    }
    
    private void reactThreat(Entity threat) {
    	this.moveAwayFromEntity(threat, getSpeed());
    }
    
    private void reactDesire(Entity desire) {
    	this.moveToEntity(desire, getSpeed());
    }
    
    private void wander() {
    	if (getWorld().isInWorld(this)) {
    		this.moveForward(getSpeed());
    	} else {
    		this.moveToCenter(getSpeed());
    	}
    }
    
    public double getSpeed() {
        return speedProperty.get();
    }

    public void setSpeed(double speed) {
        speedProperty.set(speed);
    }

    public DoubleProperty speedProperty() {
        return speedProperty;
    }
    
    public LiveResources getResources() {
    	return resources;
    }
    
    public Resources getRemainingResources() {
    	return resources;
    }
    
    public void die() {
    	getWorld().despawnCreature(this);
    }

}

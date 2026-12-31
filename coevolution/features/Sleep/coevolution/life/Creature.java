package coevolution.life;

import coevolution.environment.World;
import coevolution.life.resources.Resources;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;

public class Creature {
    private BooleanProperty isSleeping;
    
    public Creature(World world, double x, double y, double lookingAt) {
    	if (this.isSafeSleepPlace()) {
    		this.isSleeping = new SimpleBooleanProperty(true);
    	} else {
    		this.isSleeping = new SimpleBooleanProperty(false);
    	}
    }
    
    // don't move/think if asleep
    public void step() {
	    if (this.isSleeping()) {
			this.sleep();
			return;
		}
	    if (getEnergy() < getEnergyToShelter() + 2*getStepCost(getSpeed()) && this.hasNecesities()) {
			// if not enough energy to set next step and still get to edge, then go to edge now.
			moveToShelter(getSpeed());
			return;
		}
	    original();
    }
    
    // falling asleep and waking up
    public void fallAsleep() {
    	if (this.isSafeSleepPlace() && this.hasNecesities()) {
    		this.consumeNecesities();
    		fallAsleepSafely();
    	} else {
    		this.die();
    	}
    }
    
    private void fallAsleepSafely() {
    	isSleeping.set(true);
    }
    
    public void wakeUp() {
    	isSleeping.set(false);
    }
    
    private boolean isSafeSleepPlace() {
    	// the edge is a safe place to sleep
    	return !getWorld().isInWorld(this);
    }
    
    private boolean hasNecesities() { 
    	return original() && getResources().isEnoughFor(Resources.minSurvivalResources(getWorld().getConfig()));
    }
    
    private void consumeNecesities() {
    	getResources().subtract(Resources.minSurvivalResources(getWorld().getConfig()));
    }
    
    public Resources getRemainingResources() {
    	if (isSleeping()) {
    		return original();
    	} else {
    		return original().minus(Resources.minSurvivalResources(getWorld().getConfig()));
    	}
    }
    
    // methods while sleeping
    private void sleep() {
    }
    
    // sleep related getters/properties
    public boolean isSleeping() {
    	return isSleeping.get();
    }
    
    public ReadOnlyBooleanProperty isSleepingProperty() {
    	return isSleeping;
    }
}

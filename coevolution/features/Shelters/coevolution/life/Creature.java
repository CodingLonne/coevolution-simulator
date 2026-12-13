package coevolution.life;

import coevolution.environment.Shelter;

public class Creature {
	private Shelter shelter;
	
	private boolean isSafeSleepPlace() {
		return original() || isSheltered();
	}
	
	public boolean isSheltered() {
		return shelter != null;
	}
	
	public boolean shelter(Shelter target) {
		if (target.addCreature(this)) {
			this.shelter = target;
			return true;
		}
		return false;
	}
	
	public void unShelter() {
		if (shelter != null) {
			shelter.removeCreature(this);
			shelter = null;
		}
	}
	
	public void wakeUp() {
		original();
		unShelter();
	}
	
	public void die() {
		unShelter();
		original();
	}
	
	private boolean isShelterCloserThanEdge(Shelter target) {
		return target != null
			&& target.distanceToBorder(this) < getWorld().getDistanceToEdge(this);
	}
	
	private double getEnergyToShelter() {
		Shelter target = getWorld().getClosestShelter(this);
		if (!isShelterCloserThanEdge(target)) {
			return original();
		}
		double neededSteps = Math.ceil(target.distanceToBorder(this));
		return neededSteps * getStepCost(getSpeed());
	}
	
	private void moveToShelter(double speed) {
		if (isSheltered()) {
			this.fallAsleep();
			return;
		}
		Shelter target = getWorld().getClosestShelter(this);
		if (!isShelterCloserThanEdge(target)) {
			original(speed);
			return;
		}
		if (target.contains(this) && this.shelter(target)) {
			this.fallAsleep();
			return;
		}
		this.moveToEntity(target, speed);
	}
}

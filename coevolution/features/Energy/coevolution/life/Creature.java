package coevolution.life;

import coevolution.environment.World;
import coevolution.life.resources.Resources;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import java.util.ArrayList;
import java.util.List;
import java.lang.Math;

public class Creature {
	private DoubleProperty energyProperty;
	private DoubleProperty densityPerRadiusCubed;
	public Creature(World world, double x, double y, double lookingAt) {
		this.energyProperty = new SimpleDoubleProperty(world.getConfig().getFullEnergy());
		this.densityPerRadiusCubed = new SimpleDoubleProperty();
		// based on volume for sphere which is (4/3)*pi*r^3
		this.densityPerRadiusCubed.bind(world.getConfig().creatureDensityProperty().multiply(1.33*Math.PI));
	}
	

	public void step() {
		if (getEnergy() <= 0) {
			// if no energy
			this.fallAsleep();
			return;
		}
		if (getEnergy() < getEnergyToShelter() + 2*getStepCost(getSpeed()) && this.hasNecesities()) {
			// if not enough energy to set next step and still get to edge, then go to edge now.
			moveToShelter(getSpeed());
			return;
		}
		original();
	}
	
	private void fallAsleep() {
		// if feature Sleep is not enabled falling asleep is just a eufemism for death
		this.die();
	}
	
	private double getEnergyToShelter() {
		double neededSteps = Math.ceil(getWorld().getDistanceToEdge(this));
		double energyCost = neededSteps*getStepCost(getSpeed());	
		return energyCost;
	}
	
	private void moveToShelter(double speed) {
		this.moveToEdge(speed);
	}
	
	public void resetEnergy() {
		setEnergy(getWorld().getConfig().getFullEnergy());
	}
	
	@Override
	public void moveInDirection(double dir, double speed) {
		super.moveInDirection(dir, speed);
		setEnergy(getEnergy()-getStepCost(speed));
	}
	
	private double getStepCost(double speed) {
		double mass = getRadius()*getRadius()*getRadius()*densityPerRadiusCubed.get();
		// derived from kinetic formula: 0.5*m*v^2
		return 0.5*mass*getSpeed()*getSpeed();
	}
	
	private boolean hasNecesities() { 
    	return true;
    }

	public double getEnergy() {
		return energyProperty.get();
	}

	public void setEnergy(double energy) {
		energyProperty.set(energy);
	}

	public DoubleProperty energyProperty() {
		return energyProperty;
	}
}

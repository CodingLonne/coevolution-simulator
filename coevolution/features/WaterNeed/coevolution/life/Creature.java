package coevolution.life;

import coevolution.environment.WaterPond;

public class Creature {
	private int waterDrunkToday = 0;
	
	public void step() {
		drinkFromTouchingPond();
		original();
	}
	
	private boolean hasNecesities() {
		return original() && getWorld().getConfig().getWaterRequiredForSurvival() <= waterDrunkToday;
	}
	
	private void consumeNecesities() {
		original();
		waterDrunkToday -= getWorld().getConfig().getWaterRequiredForSurvival();
	}
	
	private void drinkFromTouchingPond() {
		if (!isThirsty()) {
			return;
		}
		for (WaterPond pond : getWorld().getWaterPonds()) {
			if (this.touches(pond)) {
				drink(pond);
				return;
			}
		}
	}
	
	public void drink(WaterPond pond) {
		waterDrunkToday += 1;
	}
	
	public boolean isThirsty() {
		return waterDrunkToday < getWorld().getConfig().getWaterRequiredForSurvival();
	}
	
	public int getWaterDrunkToday() {
		return waterDrunkToday;
	}
	
	public void setWaterDrunkToday(int waterDrunk) {
		this.waterDrunkToday = waterDrunk;
	}
}

package coevolution.life;

import java.util.List;

public class Creature {
    private boolean canHunt(Creature other) {
    	return other.isHuntable();
    }
    
    public boolean isHuntable() {
    	return true;
    }
    
    public boolean hunts(Creature other) {
    	return this.canHunt(other) && !other.canHunt(this);
    }
    
    public void step() {
    	eatAllPrey();
    	original();
    }
    
    private void eatAllPrey() {
    	for (Creature c : new ArrayList<Creature>(getWorld().getCreatures())) {
    		if (this.canHunt(c) && this.touches(c)) {
    			eatPrey(c);
    		}
    	}
    }
    
    private void eatPrey(Creature prey) {
    	setEnergy(getEnergy() + getWorld().getConfig().getMinPreyEnergyValue() + prey.getEnergy());
    	prey.die();
    	getResources().increasePreyEaten(1);
    }
}

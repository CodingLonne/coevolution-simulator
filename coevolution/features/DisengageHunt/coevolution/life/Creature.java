package coevolution.life;

import coevolution.life.Creature;
import coevolution.environment.Entity;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;

public class Creature {
	private double disengageHuntThreshold = 0;
	
	private boolean considerQuitingHunt(double currentDistance, double previousDistance) {
		double gained = currentDistance-previousDistance;
		return gained > getDisengageHuntThreshold();
	}
	
	private void reactNecessity(Entity necessity) {
		if ((this.getLastAction().equals("go to necessity") || this.getLastAction().equals("go to desire")) && 
				necessity instanceof Creature && necessity == this.getLastFocus() && 
				considerQuitingHunt(this.distanceTo(necessity), this.getLastDistanceToFocus())) {
			this.startIgnoring(necessity);
		}
    	original(necessity);
    }
    
    private void reactDesire(Entity desire) {
    	if ((this.getLastAction().equals("go to necessity") || this.getLastAction().equals("go to desire")) && 
    			desire instanceof Creature && desire == this.getLastFocus() && 
				considerQuitingHunt(this.distanceTo(desire), this.getLastDistanceToFocus())) {
			this.startIgnoring(desire);
		}
    	original(desire);
    }
    
    private double getDisengageHuntThreshold() {
    	return disengageHuntThreshold;
    }
    
    private void setDisengageHuntThreshold(double disengageThreshold) {
    	this.disengageHuntThreshold = disengageThreshold;
    }
}

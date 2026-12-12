package coevolution.life;

public class Creature {
    private boolean canHunt(Creature other) {
    	return original(other) && other.getRadius() < this.getRadius() * getWorld().getConfig().getMaxPreySize();
    }
}

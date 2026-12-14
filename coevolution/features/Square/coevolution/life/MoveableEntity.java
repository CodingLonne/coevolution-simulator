package coevolution.life;

public class MoveableEntity {
	public void moveAwayFromCoords(double coordX, double coordY, double speed) {
		double dir = Math.atan2(coordY - this.getY(), coordX - this.getX()) - Math.PI;
		if (!wouldLeaveWorld(dir, speed)) {
			original(coordX, coordY, speed);
			return;
		}
		double alongWall = getDirectionAlongWall(dir, speed);
		if (!wouldLeaveWorld(alongWall, speed)) {
			moveInDirection(alongWall, speed);
		}
	}
	
	private boolean wouldLeaveWorld(double dir, double speed) {
		double newX = getX() + Math.cos(dir) * speed;
		double newY = getY() + Math.sin(dir) * speed;
		return getWorld().isInWorld(this) && !getWorld().isInWorld(newX, newY);
	}
	
	private double getDirectionAlongWall(double dir, double speed) {
		double newX = getX() + Math.cos(dir) * speed;
		double outward;
		if (Math.abs(newX) > getWorld().getHalfSize()) {
			outward = newX > 0 ? 0 : Math.PI;
		} else {
			outward = getY() + Math.sin(dir) * speed > 0 ? Math.PI / 2 : -Math.PI / 2; 
		}
		double left = outward + Math.PI / 2;
		double right = outward - Math.PI / 2;
		return Math.cos(dir - left) >= 0 ? left : right;
	}
}

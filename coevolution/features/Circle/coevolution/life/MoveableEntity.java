package coevolution.life;

public class MoveableEntity {
	public void moveAwayFromCoords(double coordX, double coordY, double speed) {
		double dir = Math.atan2(coordY - this.getY(), coordX - this.getX()) - Math.PI;
		if (!wouldLeaveWorld(dir, speed)) {
			original(coordX, coordY, speed);
			return;
		}
		moveInDirection(getDirectionAlongEdge(dir, speed), speed);
	}
	
	private boolean wouldLeaveWorld(double dir, double speed) {
		double newX = getX() + Math.cos(dir) * speed;
		double newY = getY() + Math.sin(dir) * speed;
		return getWorld().isInWorld(this) && !getWorld().isInWorld(newX, newY);
	}
	
	private double getDirectionAlongEdge(double dir, double speed) {
		double fromCenter = Math.atan2(getY(), getX());
		double left = fromCenter + Math.PI / 2;
		double right = fromCenter - Math.PI / 2;
		boolean goLeft = Math.cos(dir - left) >= 0;
		double distanceFromCenter = distanceToCoords(0, 0);
		double halfAngle = Math.asin(Math.min(1, speed / (2 * distanceFromCenter)));
		return goLeft ? left + halfAngle : right - halfAngle;
	}
}

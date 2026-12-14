package coevolution.life;

import coevolution.environment.WaterPond;

public class MoveableEntity {
	// creatures can't walk across a pond: their center may not enter the water.
	public void moveInDirection(double dir, double speed) {
		WaterPond pond = getBlockingWaterPond(dir, speed);
		if (pond == null) {
			original(dir, speed);
			return;
		}
		// blocked: walk along the shore instead, to the side closest to where we wanted to go
		double fromPond = Math.atan2(getY() - pond.getY(), getX() - pond.getX());
		double left = fromPond + Math.PI / 2;
		double right = fromPond - Math.PI / 2;
		double alongShore = Math.cos(dir - left) >= 0 ? left : right;
		if (getBlockingWaterPond(alongShore, speed) == null) {
			original(alongShore, speed);
		} else {
			this.lastAngle = dir + Math.PI;
		}
	}
	
	// the pond this step would walk into, or null if the step is fine.
	private WaterPond getBlockingWaterPond(double dir, double speed) {
		double newX = getX() + Math.cos(dir) * speed;
		double newY = getY() + Math.sin(dir) * speed;
		for (WaterPond pond : getWorld().getWaterPonds()) {
			double distanceNow = pond.distanceTo(this);
			double distanceAfter = pond.distanceToCoords(newX, newY);
			if (distanceAfter < pond.getRadius() && distanceAfter < distanceNow) {
				return pond;
			}
		}
		return null;
	}
}

package coevolution.environment;

// a pond of water; a Structure, so it is placed once and does not move
public class WaterPond extends Structure {
	
	public WaterPond(World world, double x, double y) {
		super(world, x, y, world.getConfig().getWaterPondRadius());
		radiusProperty().bind(world.getConfig().waterPondRadiusProperty());
	}
	
}

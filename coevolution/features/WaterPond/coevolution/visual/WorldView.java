package coevolution.visual;

import coevolution.environment.WaterPond;
import coevolution.environment.World;
import javafx.scene.shape.Circle;

public class WorldView {
	private void connectToWorld(World world) {
		original(world);
		for (WaterPond pond : world.getWaterPonds()) {
			addWaterPondBody(pond);
		}
	}
	
	private void addWaterPondBody(WaterPond pond) {
		Circle body = new Circle();
		body.centerXProperty().bind(pond.xProperty().add(centerXProperty()));
		body.centerYProperty().bind(pond.yProperty().add(centerYProperty()));
		body.radiusProperty().bind(pond.radiusProperty());
		body.setFill(OurColors.waterColor);
		getChildren().add(Math.min(1, getChildren().size()), body);
	}
}

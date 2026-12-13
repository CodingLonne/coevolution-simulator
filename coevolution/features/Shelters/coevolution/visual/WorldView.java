package coevolution.visual;

import coevolution.environment.Shelter;
import coevolution.environment.World;
import javafx.scene.shape.Rectangle;

public class WorldView {
	private void connectToWorld(World world) {
		original(world);
		for (Shelter shelter : world.getShelters()) {
			addShelterBody(shelter);
		}
	}
	
	private void addShelterBody(Shelter shelter) {
		Rectangle body = new Rectangle();
		body.xProperty().bind(shelter.xProperty().add(centerXProperty()).subtract(shelter.radiusProperty()));
		body.yProperty().bind(shelter.yProperty().add(centerYProperty()).subtract(shelter.radiusProperty()));
		body.widthProperty().bind(shelter.radiusProperty().multiply(2));
		body.heightProperty().bind(shelter.radiusProperty().multiply(2));
		body.setFill(OurColors.shelterColor);
		getChildren().add(Math.min(1, getChildren().size()), body);
	}
}

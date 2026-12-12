package coevolution.visual;

import coevolution.environment.Shelter;
import coevolution.environment.World;
import javafx.collections.ListChangeListener;
import javafx.scene.shape.Rectangle;
import java.util.HashMap;
import java.util.Map;

public class WorldView {
	Map<Shelter, Rectangle> shelterBodies = new HashMap<Shelter, Rectangle>();
	
	private void connectToWorld(World world) {
		original(world);
		for (Shelter shelter : world.getShelters()) {
			addShelterBody(shelter);
		}
		world.getShelters().addListener(new ListChangeListener<Shelter>() {
			@Override
			public void onChanged(ListChangeListener.Change<? extends Shelter> change) {
				while (change.next()) {
					for (Shelter s : change.getAddedSubList()) {
						addShelterBody(s);
					}
					for (Shelter s : change.getRemoved()) {
						getChildren().remove(shelterBodies.remove(s));
					}
				}
			}
		});
	}
	
	private void addShelterBody(Shelter shelter) {
		Rectangle body = new Rectangle();
		body.xProperty().bind(shelter.xProperty().add(centerXProperty()).subtract(shelter.radiusProperty()));
		body.yProperty().bind(shelter.yProperty().add(centerYProperty()).subtract(shelter.radiusProperty()));
		body.widthProperty().bind(shelter.radiusProperty().multiply(2));
		body.heightProperty().bind(shelter.radiusProperty().multiply(2));
		body.setFill(OurColors.shelterColor);
		shelterBodies.put(shelter, body);
		getChildren().add(Math.min(1, getChildren().size()), body);
	}
}

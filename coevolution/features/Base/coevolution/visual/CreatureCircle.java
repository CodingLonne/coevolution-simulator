package coevolution.visual;

import coevolution.life.Creature;
import javafx.scene.shape.Circle;
import javafx.scene.paint.Color;

public class CreatureCircle extends Circle {
	
    public CreatureCircle(WorldView worldView, Creature creature) {
    	this.centerXProperty().bind(worldView.centerXProperty().add(creature.xProperty()));
    	this.centerYProperty().bind(worldView.centerYProperty().add(creature.yProperty()));
    	this.radiusProperty().bind(creature.radiusProperty());
    	this.setFill(OurColors.creatureColor);
    	this.setStroke(Color.BLACK);
    }
}

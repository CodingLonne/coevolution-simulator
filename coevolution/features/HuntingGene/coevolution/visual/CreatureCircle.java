package coevolution.visual;

import coevolution.life.Creature;
import javafx.beans.binding.Bindings;
import javafx.scene.paint.Paint;

public class CreatureCircle {
	public CreatureCircle(WorldView worldView, Creature creature) {
		// creatures with the hunting gene get their own color;
		this.fillProperty().bind(Bindings.when(creature.huntingProperty())
			.then((Paint) OurColors.hunterColor)
			.otherwise((Paint) OurColors.creatureColor));
	}
}

import coevolution.environment.World;
import javafx.beans.property.SimpleIntegerProperty;


public class Creature extends MoveableEntity {
	public Creature(World world, double x, double y, double lookingAt) {
    	this.statistics.put("ID", new SimpleIntegerProperty(getId()));
    	this.statistics.put("Speed", speedProperty);
	}
}
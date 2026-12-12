package coevolution.life;

import coevolution.environment.Entity;
import javafx.beans.property.StringProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.ReadOnlyStringProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.ReadOnlyObjectProperty;

public class Creature {
	
	public void fallAsleep() {
		setAction("fall asleep", null);
		original();
	}
	
	public void wakeUp() {
		setAction("wake up", null);
		original();
	}

	private void sleep() {
		setAction("sleep", null);
		original();
    }
}

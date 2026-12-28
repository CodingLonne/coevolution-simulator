package coevolution;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class CentralConfig {
	private IntegerProperty birthCooldown;
	
	public CentralConfig() {
	    this.birthCooldown = new SimpleIntegerProperty(300);
	    addConfig("birthCooldown", this.birthCooldown);
	}

	public int getBirthCooldown() {
	    return birthCooldown.get();
	}

	public void setBirthCooldown(int birthCooldown) {
		this.birthCooldown.set(birthCooldown);
	}

	public IntegerProperty birthCooldownProperty() {
	    return birthCooldown;
	}
}

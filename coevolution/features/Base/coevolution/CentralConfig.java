package coevolution;

import java.util.Set;
import java.util.Map;
import java.util.HashMap;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class CentralConfig {
	private Map<String, Object> configsByString = new HashMap<String, Object>();
	
	// config properties
	private IntegerProperty fps;
	private DoubleProperty defaultRadius;
	private DoubleProperty defaultSpeed;
	
	public CentralConfig() {
		this.fps = new SimpleIntegerProperty(100);
		this.defaultRadius = new SimpleDoubleProperty(15);
		this.defaultSpeed = new SimpleDoubleProperty(1.4);
		addConfig("fps", this.fps);
		addConfig("defaultRadius", this.defaultRadius);
		addConfig("defaultSpeed", this.defaultSpeed);
	}
	
	private void addConfig(String name, Object property) {
		configsByString.put(name, property);
	}
	
	public Object getConfig(String name) {
		return configsByString.getOrDefault(name, null);
	}
	
	public Set<String> getConfigNames() {
		return this.configsByString.keySet();
	}
	
	public int getFps() {
		return fps.get();
	}
	
	public void setFps(int fps) {
		this.fps.set(fps);
	}
	
	public IntegerProperty fpsProperty() {
		return fps;
	}

	public double getDefaultRadius() {
		return defaultRadius.get();
	}

	public void setDefaultRadius(double defaultRadius) {
		this.defaultRadius.set(defaultRadius);
	}

	public DoubleProperty defaultRadiusProperty() {
		return defaultRadius;
	}

	public double getDefaultSpeed() {
		return defaultSpeed.get();
	}

	public void setDefaultSpeed(double defaultSpeed) {
		this.defaultSpeed.set(defaultSpeed);
	}

	public DoubleProperty defaultSpeedProperty() {
		return defaultSpeed;
	}
}

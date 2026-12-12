package coevolution.life;

import coevolution.environment.Entity;
import javafx.beans.property.StringProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.ReadOnlyStringProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.ReadOnlyObjectProperty;

public class Creature {
    private StringProperty currentActionProperty = new SimpleStringProperty("");
    private ObjectProperty<Entity> focussedEntityProperty = new SimpleObjectProperty<Entity>(null);
    private double distanceFocussedEntity = 0;
    
    private String lastAction = "";
    private Entity lastFocus = null;
    private double lastDistanceTo = 0;


    public void step() {
        this.lastAction = currentActionProperty.get();
        this.lastFocus = focussedEntityProperty.get();
        this.lastDistanceTo = distanceFocussedEntity;
        original();
    }

    private void reactNecessity(Entity necessity) {
        setAction("go to necessity", necessity);
    	original(necessity);
    }
    
    private void reactThreat(Entity threat) {
    	setAction("run from threat", threat);
    	original(threat);
    }
    
    private void reactDesire(Entity desire) {
    	setAction("go to desire", desire);
    	original(desire);
    }
    
    private void wander() {
    	setAction("wander", null);
    	original();
    }

    public String getCurrentAction() {
        return currentActionProperty.get();
    }

    public Entity getCurrentFocus() {
        return focussedEntityProperty.get();
    }

    private void setAction(String action, Entity reactingTo) {
        currentActionProperty.set(action);
        focussedEntityProperty.set(reactingTo);
        if (focussedEntityProperty.get() != null) {
        	distanceFocussedEntity = this.distanceTo(reactingTo);
        }
    }

    public ReadOnlyStringProperty currentActionProperty() {
        return currentActionProperty;
    }

    public ReadOnlyObjectProperty<Entity> focussedEntityProperty() {
        return focussedEntityProperty;
    }
    
    private String getLastAction() {
    	return lastAction;
    }
    
    private Entity getLastFocus() {
    	return lastFocus;
    }
    
    private double getLastDistanceToFocus() {
    	return lastDistanceTo;
    }
}

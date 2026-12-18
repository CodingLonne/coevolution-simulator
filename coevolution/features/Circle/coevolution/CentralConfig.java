import javafx.beans.property.SimpleDoubleProperty;

public class CentralConfig {
    private SimpleDoubleProperty worldSize;

    public CentralConfig() {
        this.worldSize = new SimpleDoubleProperty(500);
        addConfig("worldSize", this.worldSize);
    }

    public double getWorldSize() {
        return worldSize.get();
    }

    public void setWorldSize(double worldSize) {
        this.worldSize.set(worldSize);
    }

    public SimpleDoubleProperty worldSizeProperty() {
        return worldSize;
    }
}

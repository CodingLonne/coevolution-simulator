package coevolution.visual;

import coevolution.environment.Food;
import coevolution.environment.World;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.ListChangeListener;
import javafx.scene.shape.Circle;

public class WorldView {
    private void connectToWorld(final World world) {
        original(world);
        world.getFoods().addListener(new ListChangeListener<Food>() {
            @Override
            public void onChanged(ListChangeListener.Change<? extends Food> change) {
                while (change.next()) {
                    for (final Food f : change.getAddedSubList()) {
                        final Circle dot = foodBodies.get(f);
                        if (dot == null) continue;
                        f.expirationTimeProperty().addListener(new ChangeListener<Number>() {
                            @Override
                            public void changed(ObservableValue<? extends Number> obs, Number oldV, Number newV) {
                                updateFoodColor(world, f, dot);
                            }
                        });
                        updateFoodColor(world, f, dot);
                    }
                }
            }
        });
    }

    private void updateFoodColor(World world, Food f, Circle dot) {
        int min = world.getConfig().getMinFoodExpirationTime();
        if (f.getExpirationTime() < min / 2) {
            dot.setFill(OurColors.spoilingFoodColor2);
        } else if (f.getExpirationTime() < min) {
            dot.setFill(OurColors.spoilingFoodColor1);
        }
    }
}
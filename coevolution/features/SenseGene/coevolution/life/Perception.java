package coevolution.life;

import coevolution.environment.Entity;
import coevolution.environment.World;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;
import java.util.function.Predicate;

public class Perception {
    //filtering
    private <T extends Entity> Stream<T> filterPerceivedAnythings(Stream<T> anythingStream) {
        return original(anythingStream).filter(limitedVision);
    }
    
    private Predicate<Entity> limitedVision = new Predicate<Entity>() {
        @Override
        public boolean test(Entity entity) {
            return getOwner().distanceTo(entity) < getOwner().getSense();
        }
    };

    
}
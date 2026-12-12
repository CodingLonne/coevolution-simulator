package coevolution.life;

import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Stream;
import coevolution.environment.Entity;

public class Perception {
	private <T extends Entity> Stream<T> filterPerceivedAnythings(Stream<T> anythingStream) {
        return original(anythingStream).filter(excludeIgnored);
    }
	
	private Predicate<Entity> excludeIgnored = new Predicate<Entity>() {
        @Override
        public boolean test(Entity c) {
            return !owner.getIgnored().contains(c.getId());
        }
    };
}

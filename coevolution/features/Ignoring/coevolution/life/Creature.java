package coevolution.life;

import java.util.List;

public class Creature {
    private List<Integer> ignoredEntities = new ArrayList<Integer>();
    
    private void startIgnoring(Entity entity) {
    	ignoredEntities.add(entity.getId());
    }
    
    public List<Integer> getIgnored() {
    	return ignoredEntities;
    }
}

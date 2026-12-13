package coevolution.environment;

public class World {
	public boolean isFreeForStructure(Structure candidate) {
		return isInWorld(candidate) && getDistanceToEdge(candidate) >= candidate.getRadius();
	}
}

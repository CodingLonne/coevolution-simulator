package coevolution.life;

// selected automatically exactly when both are selected (see model.xml)
public class Creature {
	// hunters can't eat creatures that are inside a shelter
	public boolean isHuntable() {
		return original() && !isSheltered();
	}
}

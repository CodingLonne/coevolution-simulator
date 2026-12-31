package coevolution.life.resources;

public class LiveResources extends Resources {
	public static LiveResources empty() {
		return new LiveResources();
	}
	
    public void subtract(Resources resources) {}
}

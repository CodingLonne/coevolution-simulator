package coevolution.environment;

public class World {
	
    public void removeAllFood() {
    	foods.clear();
    }
	private void night() {
		original();
		removeAllFood();
	}
}
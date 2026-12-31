package coevolution.life.resources;

public class SimpleResources extends Resources {
	private int food;
	
	public static SimpleResources empty() {
		SimpleResources newResources = original();
		newResources.setFood(0);
		return newResources;
	}
	
	public int getFood() {
        return food;
    }

    public void setFood(int food) {
        this.food = food;
    }
}

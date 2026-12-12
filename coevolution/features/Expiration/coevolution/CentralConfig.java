package coevolution;

public class CentralConfig {
  private IntegerProperty minFoodExpirationTimeProperty;
  private IntegerProperty maxFoodExpirationTimeProperty;

  public CentralConfig() {
	  this.minFoodExpirationTimeProperty = new SimpleIntegerProperty(1000);
	  this.maxFoodExpirationTimeProperty = new SimpleIntegerProperty(2000);
  }
  
  public int getMinFoodExpirationTime() {
  	return minFoodExpirationTimeProperty.get();
  }
  public int getMaxFoodExpirationTime() {
  	return maxFoodExpirationTimeProperty.get();
  }
  
  public void setMinFoodExpirationTimeProperty(int minFoodExpirationTime) {
  	minFoodExpirationTimeProperty.set(minFoodExpirationTime);
  }
  public void setMaxFoodExpirationTimeProperty(int maxFoodExpirationTime) {
  	maxFoodExpirationTimeProperty.set(maxFoodExpirationTime);
  }
}
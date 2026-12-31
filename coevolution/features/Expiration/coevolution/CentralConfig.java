package coevolution;

public class CentralConfig {
  private IntegerProperty minFoodExpirationTime;
  private IntegerProperty maxFoodExpirationTime;

  public CentralConfig() {
    this.minFoodExpirationTime = new SimpleIntegerProperty(1000);
    this.maxFoodExpirationTime = new SimpleIntegerProperty(2000);
    addConfig("minFoodExpirationTime", this.minFoodExpirationTime);
    addConfig("maxFoodExpirationTime", this.maxFoodExpirationTime);
  }

  public int getMinFoodExpirationTime() {
    return minFoodExpirationTime.get();
  }

  public void setMinFoodExpirationTime(int minFoodExpirationTime) {
    this.minFoodExpirationTime.set(minFoodExpirationTime);
  }

  public IntegerProperty minFoodExpirationTimeProperty() {
    return minFoodExpirationTime;
  }

  public int getMaxFoodExpirationTime() {
    return maxFoodExpirationTime.get();
  }

  public void setMaxFoodExpirationTime(int maxFoodExpirationTime) {
    this.maxFoodExpirationTime.set(maxFoodExpirationTime);
  }

  public IntegerProperty maxFoodExpirationTimeProperty() {
    return maxFoodExpirationTime;
  }
}
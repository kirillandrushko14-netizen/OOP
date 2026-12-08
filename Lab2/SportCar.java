package carfactory;

public class SportCar extends FuelCar {
    private static final double NO_TURBO_SPEED_RATIO = 0.9;
    private static final int PRICE_PER_HORSE_POWER = 150;

    private int horsePower;
    private int topSpeedKmh;
    private int currentSpeedKmh;
    private boolean turboEnabled;

    public SportCar(String brand, String model, String color, int basePrice,
                    int tankCapacityLiters, int consumptionPer100Km,
                    int horsePower, int topSpeedKmh) {
        super(brand, model, color, basePrice, tankCapacityLiters, consumptionPer100Km);
        this.horsePower = horsePower;
        this.topSpeedKmh = topSpeedKmh;
        this.currentSpeedKmh = 0;
        this.turboEnabled = false;
    }

    public void activateTurbo() {
        turboEnabled = true;
    }

    public void deactivateTurbo() {
        turboEnabled = false;
        currentSpeedKmh = Math.min(currentSpeedKmh, availableSpeedLimit());
    }

    public int accelerateTo(int targetSpeedKmh) {
        if (!isEngineRunning()) {
            throw new IllegalStateException("Двигатель не запущен");
        }
        currentSpeedKmh = Math.min(targetSpeedKmh, availableSpeedLimit());
        return currentSpeedKmh;
    }

    private int availableSpeedLimit() {
        return turboEnabled ? topSpeedKmh : (int) (topSpeedKmh * NO_TURBO_SPEED_RATIO);
    }

    @Override
    public int calculatePrice() {
        return getBasePrice() + horsePower * PRICE_PER_HORSE_POWER;
    }

    @Override
    public String describe() {
        return String.format("Спорткар %s %s (%s), %d л.с., максимум %d км/ч, цена: %d",
                getBrand(), getModel(), getColor(), horsePower, topSpeedKmh, calculatePrice());
    }

    public int getHorsePower() {
        return horsePower;
    }

    public void setHorsePower(int horsePower) {
        this.horsePower = horsePower;
    }

    public int getTopSpeedKmh() {
        return topSpeedKmh;
    }

    public void setTopSpeedKmh(int topSpeedKmh) {
        this.topSpeedKmh = topSpeedKmh;
    }

    public int getCurrentSpeedKmh() {
        return currentSpeedKmh;
    }

    public void setCurrentSpeedKmh(int currentSpeedKmh) {
        this.currentSpeedKmh = currentSpeedKmh;
    }

    public boolean isTurboEnabled() {
        return turboEnabled;
    }

    public void setTurboEnabled(boolean turboEnabled) {
        this.turboEnabled = turboEnabled;
    }
}

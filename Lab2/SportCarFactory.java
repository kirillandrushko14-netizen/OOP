package carfactory;

public class SportCarFactory extends CarFactory {
    private static final int BASE_PRICE = 60000;
    private static final int TANK_CAPACITY = 70;
    private static final int CONSUMPTION = 12;
    private static final int TOP_SPEED = 300;
    private static final int SHIPPING_FUEL = 15;
    private static final int MIN_HORSE_POWER = 200;

    private String defaultBrand;
    private String defaultModel;
    private int defaultHorsePower;

    public SportCarFactory(String factoryName, String country) {
        super(factoryName, country);
        this.defaultBrand = "Porsche";
        this.defaultModel = "911";
        this.defaultHorsePower = 450;
    }

    @Override
    protected Car createCar(String color) {
        validateHorsePower();
        SportCar car = new SportCar(defaultBrand, defaultModel, color, BASE_PRICE,
                TANK_CAPACITY, CONSUMPTION, defaultHorsePower, TOP_SPEED);
        resetTurbo(car);
        fillShippingFuel(car);
        return car;
    }

    private void validateHorsePower() {
        if (defaultHorsePower < MIN_HORSE_POWER) {
            throw new IllegalStateException("Слишком слабый двигатель для спорткара");
        }
    }

    private void resetTurbo(SportCar car) {
        car.deactivateTurbo();
    }

    private void fillShippingFuel(SportCar car) {
        car.refuel(SHIPPING_FUEL);
    }

    public String buildLabel() {
        return defaultBrand + " " + defaultModel + ", " + defaultHorsePower + " л.с.";
    }

    public String getDefaultBrand() {
        return defaultBrand;
    }

    public void setDefaultBrand(String defaultBrand) {
        this.defaultBrand = defaultBrand;
    }

    public String getDefaultModel() {
        return defaultModel;
    }

    public void setDefaultModel(String defaultModel) {
        this.defaultModel = defaultModel;
    }

    public int getDefaultHorsePower() {
        return defaultHorsePower;
    }

    public void setDefaultHorsePower(int defaultHorsePower) {
        this.defaultHorsePower = defaultHorsePower;
    }
}

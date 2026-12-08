package carfactory;

public class ElectricCarFactory extends CarFactory {
    private static final int BASE_PRICE = 25000;
    private static final int FULL_RANGE = 500;
    private static final int SHIPPING_CHARGE_PERCENT = 80;

    private String defaultBrand;
    private String defaultModel;
    private int defaultBatteryCapacityKwh;

    public ElectricCarFactory(String factoryName, String country) {
        super(factoryName, country);
        this.defaultBrand = "Tesla";
        this.defaultModel = "Model 3";
        this.defaultBatteryCapacityKwh = 75;
    }

    @Override
    protected Car createCar(String color) {
        validateBatteryCapacity();
        ElectricCar car = new ElectricCar(defaultBrand, defaultModel, color, BASE_PRICE,
                defaultBatteryCapacityKwh, FULL_RANGE);
        installBattery(car);
        return car;
    }

    private void validateBatteryCapacity() {
        if (defaultBatteryCapacityKwh <= 0) {
            throw new IllegalStateException("Ёмкость батареи должна быть положительной");
        }
    }

    private void installBattery(ElectricCar car) {
        car.charge(SHIPPING_CHARGE_PERCENT);
    }

    public String buildLabel() {
        return defaultBrand + " " + defaultModel + ", батарея " + defaultBatteryCapacityKwh + " кВт·ч";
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

    public int getDefaultBatteryCapacityKwh() {
        return defaultBatteryCapacityKwh;
    }

    public void setDefaultBatteryCapacityKwh(int defaultBatteryCapacityKwh) {
        this.defaultBatteryCapacityKwh = defaultBatteryCapacityKwh;
    }
}

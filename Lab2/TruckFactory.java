package carfactory;

public class TruckFactory extends CarFactory {
    private static final int BASE_PRICE = 50000;
    private static final int TANK_CAPACITY = 400;
    private static final int CONSUMPTION = 30;
    private static final int HEAVY_PAYLOAD_KG = 12000;
    private static final int LIGHT_AXLES = 2;
    private static final int HEAVY_AXLES = 3;
    private static final int SHIPPING_FUEL = 50;

    private String defaultBrand;
    private String defaultModel;
    private int defaultPayloadKg;

    public TruckFactory(String factoryName, String country) {
        super(factoryName, country);
        this.defaultBrand = "MAN";
        this.defaultModel = "TGX";
        this.defaultPayloadKg = 18000;
    }

    @Override
    protected Car createCar(String color) {
        validatePayload();
        Truck truck = new Truck(defaultBrand, defaultModel, color, BASE_PRICE,
                TANK_CAPACITY, CONSUMPTION, defaultPayloadKg, calculateAxlesCount());
        fillShippingFuel(truck);
        return truck;
    }

    private void validatePayload() {
        if (defaultPayloadKg <= 0) {
            throw new IllegalStateException("Грузоподъёмность должна быть положительной");
        }
    }

    private int calculateAxlesCount() {
        return defaultPayloadKg > HEAVY_PAYLOAD_KG ? HEAVY_AXLES : LIGHT_AXLES;
    }

    private void fillShippingFuel(Truck truck) {
        truck.refuel(SHIPPING_FUEL);
    }

    public String buildLabel() {
        return defaultBrand + " " + defaultModel + ", " + defaultPayloadKg + " кг";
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

    public int getDefaultPayloadKg() {
        return defaultPayloadKg;
    }

    public void setDefaultPayloadKg(int defaultPayloadKg) {
        this.defaultPayloadKg = defaultPayloadKg;
    }
}

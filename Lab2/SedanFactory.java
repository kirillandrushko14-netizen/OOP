package carfactory;

public class SedanFactory extends CarFactory {
    private static final int BASE_PRICE = 20000;
    private static final int TANK_CAPACITY = 60;
    private static final int CONSUMPTION = 7;
    private static final int TRUNK_VOLUME = 500;
    private static final int SHIPPING_FUEL = 10;
    private static final int MIN_DOORS = 2;
    private static final int MAX_DOORS = 5;

    private String defaultBrand;
    private String defaultModel;
    private int defaultDoorsCount;

    public SedanFactory(String factoryName, String country) {
        super(factoryName, country);
        this.defaultBrand = "Toyota";
        this.defaultModel = "Camry";
        this.defaultDoorsCount = 4;
    }

    @Override
    protected Car createCar(String color) {
        validateDoorsCount();
        Sedan sedan = new Sedan(defaultBrand, defaultModel, color, BASE_PRICE,
                TANK_CAPACITY, CONSUMPTION, defaultDoorsCount, TRUNK_VOLUME);
        fillShippingFuel(sedan);
        return sedan;
    }

    private void validateDoorsCount() {
        if (defaultDoorsCount < MIN_DOORS || defaultDoorsCount > MAX_DOORS) {
            throw new IllegalStateException("Недопустимое число дверей у седана");
        }
    }

    private void fillShippingFuel(Sedan sedan) {
        sedan.refuel(SHIPPING_FUEL);
    }

    public String buildLabel() {
        return defaultBrand + " " + defaultModel + ", дверей: " + defaultDoorsCount;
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

    public int getDefaultDoorsCount() {
        return defaultDoorsCount;
    }

    public void setDefaultDoorsCount(int defaultDoorsCount) {
        this.defaultDoorsCount = defaultDoorsCount;
    }
}

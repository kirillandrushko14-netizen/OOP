package carfactory;

public abstract class CarFactory {
    private String factoryName;
    private String country;
    private int producedCount;
    private long totalRevenue;

    protected CarFactory(String factoryName, String country) {
        this.factoryName = factoryName;
        this.country = country;
        this.producedCount = 0;
        this.totalRevenue = 0;
    }

    protected abstract Car createCar(String color);

    public final Car orderCar(String color) {
        Car car = createCar(color);
        prepareCar(car);
        registerProduction(car);
        return car;
    }

    protected void prepareCar(Car car) {
        if (car.getMileageKm() != 0 || car.isEngineRunning()) {
            throw new IllegalStateException("Новый автомобиль не прошёл предпродажную проверку");
        }
        if (car.calculatePrice() <= 0) {
            throw new IllegalStateException("Цена автомобиля не определена");
        }
    }

    private void registerProduction(Car car) {
        producedCount++;
        totalRevenue += car.calculatePrice();
    }

    public String getProductionReport() {
        return String.format("Завод «%s» (%s): выпущено %d, стоимость выпуска %d",
                factoryName, country, producedCount, totalRevenue);
    }

    public String getFactoryName() {
        return factoryName;
    }

    public void setFactoryName(String factoryName) {
        this.factoryName = factoryName;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public int getProducedCount() {
        return producedCount;
    }

    protected void setProducedCount(int producedCount) {
        this.producedCount = producedCount;
    }

    public long getTotalRevenue() {
        return totalRevenue;
    }

    protected void setTotalRevenue(long totalRevenue) {
        this.totalRevenue = totalRevenue;
    }
}

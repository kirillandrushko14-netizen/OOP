package carfactory;

public abstract class Car {
    private String brand;
    private String model;
    private String color;
    private int basePrice;
    private int mileageKm;
    private boolean engineRunning;

    protected Car(String brand, String model, String color, int basePrice) {
        this.brand = brand;
        this.model = model;
        this.color = color;
        this.basePrice = basePrice;
        this.mileageKm = 0;
        this.engineRunning = false;
    }

    public void startEngine() {
        engineRunning = true;
    }

    public void stopEngine() {
        engineRunning = false;
    }

    public void drive(int km) {
        if (!engineRunning) {
            throw new IllegalStateException("Двигатель не запущен");
        }
        if (km <= 0) {
            throw new IllegalArgumentException("Расстояние должно быть положительным");
        }
        mileageKm += km;
    }

    public abstract int calculatePrice();

    public abstract String describe();

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(int basePrice) {
        this.basePrice = basePrice;
    }

    public int getMileageKm() {
        return mileageKm;
    }

    public void setMileageKm(int mileageKm) {
        this.mileageKm = mileageKm;
    }

    public boolean isEngineRunning() {
        return engineRunning;
    }

    public void setEngineRunning(boolean engineRunning) {
        this.engineRunning = engineRunning;
    }
}

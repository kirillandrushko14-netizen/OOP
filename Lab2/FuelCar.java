package carfactory;

public abstract class FuelCar extends Car implements Refuelable {
    private int tankCapacityLiters;
    private int fuelLevelLiters;
    private int consumptionPer100Km;

    protected FuelCar(String brand, String model, String color, int basePrice,
                      int tankCapacityLiters, int consumptionPer100Km) {
        super(brand, model, color, basePrice);
        this.tankCapacityLiters = tankCapacityLiters;
        this.consumptionPer100Km = consumptionPer100Km;
        this.fuelLevelLiters = 0;
    }

    @Override
    public void refuel(int liters) {
        if (liters <= 0) {
            throw new IllegalArgumentException("Объём топлива должен быть положительным");
        }
        fuelLevelLiters = Math.min(tankCapacityLiters, fuelLevelLiters + liters);
    }

    public boolean isTankFull() {
        return fuelLevelLiters == tankCapacityLiters;
    }

    public int calculateFuelNeeded(int km) {
        return (km * consumptionPer100Km + 99) / 100;
    }

    @Override
    public void drive(int km) {
        int needed = calculateFuelNeeded(km);
        if (needed > fuelLevelLiters) {
            throw new IllegalStateException("Недостаточно топлива для поездки");
        }
        super.drive(km);
        fuelLevelLiters -= needed;
    }

    public int getTankCapacityLiters() {
        return tankCapacityLiters;
    }

    public void setTankCapacityLiters(int tankCapacityLiters) {
        this.tankCapacityLiters = tankCapacityLiters;
    }

    @Override
    public int getFuelLevelLiters() {
        return fuelLevelLiters;
    }

    public void setFuelLevelLiters(int fuelLevelLiters) {
        this.fuelLevelLiters = fuelLevelLiters;
    }

    public int getConsumptionPer100Km() {
        return consumptionPer100Km;
    }

    public void setConsumptionPer100Km(int consumptionPer100Km) {
        this.consumptionPer100Km = consumptionPer100Km;
    }
}

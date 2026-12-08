package carfactory;

public class Sedan extends FuelCar {
    private static final int PRICE_PER_TRUNK_LITER = 20;

    private int doorsCount;
    private int trunkVolumeLiters;
    private int loadedLiters;
    private boolean sunroofOpen;

    public Sedan(String brand, String model, String color, int basePrice,
                 int tankCapacityLiters, int consumptionPer100Km,
                 int doorsCount, int trunkVolumeLiters) {
        super(brand, model, color, basePrice, tankCapacityLiters, consumptionPer100Km);
        this.doorsCount = doorsCount;
        this.trunkVolumeLiters = trunkVolumeLiters;
        this.loadedLiters = 0;
        this.sunroofOpen = false;
    }

    public void loadLuggage(int liters) {
        if (liters <= 0 || liters > freeTrunkVolume()) {
            throw new IllegalArgumentException("Багаж не помещается в багажник");
        }
        loadedLiters += liters;
    }

    public void toggleSunroof() {
        sunroofOpen = !sunroofOpen;
    }

    public int freeTrunkVolume() {
        return trunkVolumeLiters - loadedLiters;
    }

    @Override
    public int calculatePrice() {
        return getBasePrice() + trunkVolumeLiters * PRICE_PER_TRUNK_LITER;
    }

    @Override
    public String describe() {
        return String.format("Седан %s %s (%s), дверей: %d, свободно в багажнике: %d л, цена: %d",
                getBrand(), getModel(), getColor(), doorsCount, freeTrunkVolume(), calculatePrice());
    }

    public int getDoorsCount() {
        return doorsCount;
    }

    public void setDoorsCount(int doorsCount) {
        this.doorsCount = doorsCount;
    }

    public int getTrunkVolumeLiters() {
        return trunkVolumeLiters;
    }

    public void setTrunkVolumeLiters(int trunkVolumeLiters) {
        this.trunkVolumeLiters = trunkVolumeLiters;
    }

    public int getLoadedLiters() {
        return loadedLiters;
    }

    public void setLoadedLiters(int loadedLiters) {
        this.loadedLiters = loadedLiters;
    }

    public boolean isSunroofOpen() {
        return sunroofOpen;
    }

    public void setSunroofOpen(boolean sunroofOpen) {
        this.sunroofOpen = sunroofOpen;
    }
}

package carfactory;

public class Truck extends FuelCar {
    private static final int TRAILER_PAYLOAD_KG = 10000;
    private static final int PRICE_PER_PAYLOAD_KG = 10;
    private static final int PRICE_PER_AXLE = 2000;

    private int payloadKg;
    private int loadedKg;
    private int axlesCount;
    private boolean trailerAttached;

    public Truck(String brand, String model, String color, int basePrice,
                 int tankCapacityLiters, int consumptionPer100Km,
                 int payloadKg, int axlesCount) {
        super(brand, model, color, basePrice, tankCapacityLiters, consumptionPer100Km);
        this.payloadKg = payloadKg;
        this.axlesCount = axlesCount;
        this.loadedKg = 0;
        this.trailerAttached = false;
    }

    public void loadCargo(int kg) {
        if (kg <= 0 || kg > remainingPayloadKg()) {
            throw new IllegalArgumentException("Груз превышает грузоподъёмность");
        }
        loadedKg += kg;
    }

    public void unloadCargo(int kg) {
        if (kg <= 0 || kg > loadedKg) {
            throw new IllegalArgumentException("Нельзя выгрузить столько груза");
        }
        loadedKg -= kg;
    }

    public int remainingPayloadKg() {
        int trailerBonus = trailerAttached ? TRAILER_PAYLOAD_KG : 0;
        return payloadKg + trailerBonus - loadedKg;
    }

    public void attachTrailer() {
        trailerAttached = true;
    }

    public void detachTrailer() {
        if (loadedKg > payloadKg) {
            throw new IllegalStateException("Сначала выгрузите груз из прицепа");
        }
        trailerAttached = false;
    }

    @Override
    public int calculatePrice() {
        return getBasePrice() + payloadKg * PRICE_PER_PAYLOAD_KG + axlesCount * PRICE_PER_AXLE;
    }

    @Override
    public String describe() {
        return String.format("Грузовик %s %s (%s), грузоподъёмность %d кг, осей: %d, цена: %d",
                getBrand(), getModel(), getColor(), payloadKg, axlesCount, calculatePrice());
    }

    public int getPayloadKg() {
        return payloadKg;
    }

    public void setPayloadKg(int payloadKg) {
        this.payloadKg = payloadKg;
    }

    public int getLoadedKg() {
        return loadedKg;
    }

    public void setLoadedKg(int loadedKg) {
        this.loadedKg = loadedKg;
    }

    public int getAxlesCount() {
        return axlesCount;
    }

    public void setAxlesCount(int axlesCount) {
        this.axlesCount = axlesCount;
    }

    public boolean isTrailerAttached() {
        return trailerAttached;
    }

    public void setTrailerAttached(boolean trailerAttached) {
        this.trailerAttached = trailerAttached;
    }
}

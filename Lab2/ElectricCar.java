package carfactory;

public class ElectricCar extends Car implements Chargeable {
    private static final int MAX_CHARGE_PERCENT = 100;
    private static final int PRICE_PER_KWH = 300;

    private int batteryCapacityKwh;
    private int chargeLevelPercent;
    private int fullRangeKm;

    public ElectricCar(String brand, String model, String color, int basePrice,
                       int batteryCapacityKwh, int fullRangeKm) {
        super(brand, model, color, basePrice);
        this.batteryCapacityKwh = batteryCapacityKwh;
        this.fullRangeKm = fullRangeKm;
        this.chargeLevelPercent = 0;
    }

    @Override
    public void charge(int percent) {
        if (percent <= 0) {
            throw new IllegalArgumentException("Заряд должен быть положительным");
        }
        chargeLevelPercent = Math.min(MAX_CHARGE_PERCENT, chargeLevelPercent + percent);
    }

    public void consumeCharge(int km) {
        int usedPercent = (int) Math.ceil(km * (double) MAX_CHARGE_PERCENT / fullRangeKm);
        chargeLevelPercent = Math.max(0, chargeLevelPercent - usedPercent);
    }

    public int estimateRangeKm() {
        return fullRangeKm * chargeLevelPercent / MAX_CHARGE_PERCENT;
    }

    @Override
    public void drive(int km) {
        if (km > estimateRangeKm()) {
            throw new IllegalStateException("Недостаточно заряда для поездки");
        }
        super.drive(km);
        consumeCharge(km);
    }

    @Override
    public int calculatePrice() {
        return getBasePrice() + batteryCapacityKwh * PRICE_PER_KWH;
    }

    @Override
    public String describe() {
        return String.format("Электромобиль %s %s (%s), батарея %d кВт·ч, заряд %d%%, цена: %d",
                getBrand(), getModel(), getColor(), batteryCapacityKwh,
                chargeLevelPercent, calculatePrice());
    }

    public int getBatteryCapacityKwh() {
        return batteryCapacityKwh;
    }

    public void setBatteryCapacityKwh(int batteryCapacityKwh) {
        this.batteryCapacityKwh = batteryCapacityKwh;
    }

    @Override
    public int getChargeLevelPercent() {
        return chargeLevelPercent;
    }

    public void setChargeLevelPercent(int chargeLevelPercent) {
        this.chargeLevelPercent = chargeLevelPercent;
    }

    public int getFullRangeKm() {
        return fullRangeKm;
    }

    public void setFullRangeKm(int fullRangeKm) {
        this.fullRangeKm = fullRangeKm;
    }
}

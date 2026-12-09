package delivery;

public final class CourierTrip {
    private final Courier courier;
    private final long pickedUpAt, deliveredAt, returnedAt;

    CourierTrip(Courier courier, long pickedUpAt, long deliveredAt, long returnedAt) {
        this.courier = courier;
        this.pickedUpAt = pickedUpAt;
        this.deliveredAt = deliveredAt;
        this.returnedAt = returnedAt;
    }

    public Courier getCourier() { return courier; }
    public long getPickedUpAt() { return pickedUpAt; }
    public long getDeliveredAt() { return deliveredAt; }
    public long getReturnedAt() { return returnedAt; }
}

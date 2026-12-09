package delivery;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class Order {
    private final User user;
    private final List<OrderItem> items = new ArrayList<>();
    private OrderStatus status = OrderStatus.NEW;
    private PickingTask picking;
    private CourierTrip trip;

    Order(User user) { this.user = user; }

    public Order add(Product product, int quantity) {
        if (status != OrderStatus.NEW) throw new IllegalStateException("Заказ уже отправлен");
        items.add(new OrderItem(product, quantity));
        return this;
    }

    void accept(List<OrderItem> available, PickingTask picking, CourierTrip trip) {
        items.clear();
        items.addAll(available);
        this.picking = picking;
        this.trip = trip;
        status = OrderStatus.ACCEPTED;
    }

    void reject() { status = OrderStatus.REJECTED; }

    void markDelivered() { status = OrderStatus.DELIVERED; }

    public User getUser() { return user; }
    public List<OrderItem> getItems() { return Collections.unmodifiableList(items); }
    public OrderStatus getStatus() { return status; }
    public PickingTask getPicking() { return picking; }
    public CourierTrip getTrip() { return trip; }
}

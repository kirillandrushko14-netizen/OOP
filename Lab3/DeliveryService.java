package delivery;

import java.util.*;

public final class DeliveryService {
    private final Clock clock;
    private final Warehouse warehouse;
    private final Set<User> users = new HashSet<>();
    private final List<Order> orders = new ArrayList<>();

    public DeliveryService(Clock clock, Warehouse warehouse) {
        this.clock = clock;
        this.warehouse = warehouse;
    }

    public User registerUser(String name, int x, int y) {
        User user = new User(name, new Point(x, y));
        users.add(user);
        return user;
    }

    public Order submit(Order order) {
        if (!users.contains(order.getUser())) throw new IllegalStateException("Пользователь не зарегистрирован");
        if (order.getStatus() != OrderStatus.NEW) throw new IllegalStateException("Заказ уже отправлен");
        warehouse.accept(order);
        orders.add(order);
        return order;
    }

    public void advance(long seconds) {
        clock.advance(seconds);
        for (Order o : orders)
            if (o.getStatus() == OrderStatus.ACCEPTED && o.getTrip().getDeliveredAt() <= clock.getNow())
                o.markDelivered();
        warehouse.paySalaries();
    }
}

package delivery;

import java.util.*;

public final class Warehouse {
    private static final long PICK_SECONDS = 45;
    private static final long SECONDS_PER_UNIT = 30;
    private static final long EXIT_SECONDS = 60;
    private static final long HANDOVER_SECONDS = 60;

    private final Point location;
    private final Clock clock;
    private final Stock stock = new Stock();
    private final List<Worker> workers = new ArrayList<>();

    public Warehouse(Point location, Clock clock) {
        this.location = location;
        this.clock = clock;
    }

    public int getStock(Product product) { return stock.get(product); }

    public void orderSupplier(Supplier supplier, List<OrderItem> request) {
        for (OrderItem item : supplier.deliver(request)) stock.add(item.getProduct(), item.getQuantity());
    }

    public void assignShift(Worker worker, int hours) {
        worker.startShift(hours);
        if (!workers.contains(worker)) workers.add(worker);
    }

    void paySalaries() { workers.forEach(Worker::settle); }

    void accept(Order order) {
        Map<Product, Integer> wanted = new LinkedHashMap<>();
        for (OrderItem i : order.getItems()) wanted.merge(i.getProduct(), i.getQuantity(), Integer::sum);

        List<OrderItem> available = new ArrayList<>();
        wanted.forEach((p, q) -> {
            int n = Math.min(q, stock.get(p));
            if (n > 0) available.add(new OrderItem(p, n));
        });

        long now = clock.getNow();
        long pickEnd = now + PICK_SECONDS * available.size();
        Picker picker = available.isEmpty() ? null : find(Picker.class, now, pickEnd);
        Courier courier = picker == null ? null : find(Courier.class, pickEnd, pickEnd);
        if (courier == null) {
            order.reject();
            return;
        }

        long walk = Math.round(order.getUser().getAddress().distanceTo(location) * SECONDS_PER_UNIT);
        long delivered = pickEnd + EXIT_SECONDS + walk + HANDOVER_SECONDS;
        long returned = delivered + walk;

        for (OrderItem i : available) stock.remove(i.getProduct(), i.getQuantity());
        picker.occupyUntil(pickEnd);
        courier.occupyUntil(returned);
        order.accept(available, new PickingTask(picker, now, pickEnd),
                new CourierTrip(courier, pickEnd, delivered, returned));
    }

    private <T extends Worker> T find(Class<T> type, long from, long to) {
        return workers.stream().filter(type::isInstance).map(type::cast)
                .filter(w -> w.isFree(from) && w.onShift(to))
                .findFirst().orElse(null);
    }
}

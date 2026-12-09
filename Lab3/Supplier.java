package delivery;

import java.util.ArrayList;
import java.util.List;

public final class Supplier {
    private final String name;
    private final Stock stock;

    public Supplier(String name, Stock stock) {
        this.name = name;
        this.stock = stock;
    }

    public List<OrderItem> deliver(List<OrderItem> request) {
        List<OrderItem> delivered = new ArrayList<>();
        for (OrderItem item : request) {
            int n = Math.min(item.getQuantity(), stock.get(item.getProduct()));
            if (n > 0) {
                stock.remove(item.getProduct(), n);
                delivered.add(new OrderItem(item.getProduct(), n));
            }
        }
        return delivered;
    }

    public String getName() { return name; }
}

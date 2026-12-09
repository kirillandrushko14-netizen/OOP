package delivery;

import java.util.HashMap;
import java.util.Map;

public final class Stock {
    private final Map<Product, Integer> amounts = new HashMap<>();

    public int get(Product product) { return amounts.getOrDefault(product, 0); }

    public void add(Product product, int quantity) { amounts.merge(product, quantity, Integer::sum); }

    void remove(Product product, int quantity) {
        if (quantity > get(product)) throw new IllegalStateException("Недостаточно товара: " + product);
        amounts.merge(product, -quantity, Integer::sum);
    }
}

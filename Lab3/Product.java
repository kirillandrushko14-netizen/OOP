package delivery;

public final class Product {
    private final String name;

    public Product(String name) { this.name = name; }

    public String getName() { return name; }

    @Override public String toString() { return name; }
}

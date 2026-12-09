package delivery;

public final class User {
    private final String name;
    private final Point address;

    User(String name, Point address) {
        this.name = name;
        this.address = address;
    }

    public Order makeOrder() { return new Order(this); }

    public String getName() { return name; }
    public Point getAddress() { return address; }
}

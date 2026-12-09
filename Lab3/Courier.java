package delivery;

public final class Courier extends Worker {
    public Courier(String name, Clock clock) { super(name, clock); }

    @Override public String getRole() { return "Курьер"; }
}

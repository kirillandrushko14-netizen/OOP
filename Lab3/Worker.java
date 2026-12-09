package delivery;

public abstract class Worker {
    public static final int RATE_PER_HOUR = 300;

    private final String name;
    private final Clock clock;
    private boolean working;
    private long shiftStart, shiftEnd, busyUntil;
    private int shiftHours, balance;

    protected Worker(String name, Clock clock) {
        this.name = name;
        this.clock = clock;
    }

    void startShift(int hours) {
        settle();
        if (working) throw new IllegalStateException(name + ": смена еще идет");
        if (hours <= 0) throw new IllegalArgumentException("Смена должна быть > 0 часов");
        working = true;
        shiftHours = hours;
        shiftStart = clock.getNow();
        shiftEnd = shiftStart + hours * 3600L;
    }

    void settle() {
        if (working && clock.getNow() >= shiftEnd) {
            balance += shiftHours * RATE_PER_HOUR;
            working = false;
        }
    }

    boolean onShift(long t) {
        settle();
        return working && t >= shiftStart && t < shiftEnd;
    }

    boolean isFree(long t) { return onShift(t) && t >= busyUntil; }

    void occupyUntil(long t) { busyUntil = t; }

    public int getBalance() { settle(); return balance; }
    public String getName() { return name; }
    public abstract String getRole();
}

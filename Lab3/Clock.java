package delivery;

public final class Clock {
    private long now;

    public long getNow() { return now; }

    void advance(long seconds) {
        if (seconds < 0) throw new IllegalArgumentException("Время не идет назад");
        now += seconds;
    }
}

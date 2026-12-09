package delivery;

public final class Point {
    private final int x, y;

    public Point(int x, int y) {
        if (x < 1 || x > 100 || y < 1 || y > 100)
            throw new IllegalArgumentException("Координаты должны быть от 1 до 100");
        this.x = x;
        this.y = y;
    }

    public double distanceTo(Point other) { return Math.hypot(x - other.x, y - other.y); }

    public int getX() { return x; }
    public int getY() { return y; }
}

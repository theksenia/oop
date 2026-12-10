package delivery;

/** Координаты склада и адреса пользователя: от 1 до 100 по каждой оси. */
public final class Location {

    private final int x;
    private final int y;

    public Location(int x, int y) {
        if (x < 1 || x > 100 || y < 1 || y > 100) {
            throw new IllegalArgumentException("Координаты задаются в диапазоне 1..100");
        }
        this.x = x;
        this.y = y;
    }

    public int x() {
        return x;
    }

    public int y() {
        return y;
    }

    public double distanceTo(Location other) {
        return Math.hypot(x - other.x, y - other.y);
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}
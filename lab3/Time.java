package delivery;

/**
 Время модели в секундах. Время идёт только пока что-то делается.
 */
public final class Time {

    private double seconds;

    public double now() {
        return seconds;
    }

    public void pass(double duration) {
        if (duration < 0) {
            throw new IllegalArgumentException("Время не может идти назад");
        }
        seconds += duration;
    }
}
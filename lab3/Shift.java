package delivery;

/** Смена работника: с какого момента (в секундах) и сколько часов. */
public final class Shift {

    private final double start;
    private final double hours;

    public Shift(double start, double hours) {
        if (hours <= 0) {
            throw new IllegalArgumentException("Смена должна быть длиннее нуля");
        }
        this.start = start;
        this.hours = hours;
    }

    public double start() {
        return start;
    }

    public double hours() {
        return hours;
    }

    public double end() {
        return start + hours * 3600;
    }

    public boolean covers(double moment) {
        return moment >= start && moment < end();
    }
}
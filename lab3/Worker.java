package delivery;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 Работник склада. Абстрактный,тк работу задаёт наследник:
 кладовщик собирает заказы, курьер возит их пользователю.
 */
public abstract class Worker {

    public static final double RATE_PER_HOUR = 300;

    private final String name;
    private final List<Shift> completed = new ArrayList<>();
    private Shift shift;
    private double earned;

    protected Worker(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("У работника должно быть имя");
        }
        this.name = name;
    }

    public String name() {
        return name;
    }

    public Shift shift() {
        return shift;
    }

    public List<Shift> completedShifts() {
        return Collections.unmodifiableList(completed);
    }

    public double earned() {
        return earned;
    }

    public Shift startShift(double start, double hours) {
        if (shift != null) {
            throw new IllegalStateException(name + " уже работает");
        }
        shift = new Shift(start, hours);
        return shift;
    }

    public double finishShift(double moment) {
        if (shift == null) {
            throw new IllegalStateException(name + " не на смене");
        }
        double worked = Math.max(0, Math.min(shift.hours(), (moment - shift.start()) / 3600));
        double money = worked * RATE_PER_HOUR;
        earned += money;
        completed.add(shift);
        shift = null;
        return money;
    }

    public boolean isWorkingAt(double moment) {
        return shift != null && shift.covers(moment);
    }

    @Override
    public String toString() {
        return name;
    }
}
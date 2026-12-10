package delivery;

/** Курьер отвозит заказ пользователю и возвращается на склад. */
public final class Courier extends Worker {

    private double freeFrom;

    public Courier(String name) {
        super(name);
    }

    public boolean isFreeAt(double moment) {
        return isWorkingAt(moment) && moment >= freeFrom;
    }

    /** 1 минута на выход со склада, 30 секунд на единицу расстояния и минута на выдачу. */
    public static double travelTime(Location warehouse, Location user) {
        return 60 + warehouse.distanceTo(user) * 30 + 60;
    }

    /** Обратно курьер идёт столько же, сколько шёл к пользователю, без остановок. */
    public static double wayBackTime(Location warehouse, Location user) {
        return warehouse.distanceTo(user) * 30;
    }

    public void deliver(Order order, Location warehouse, Time time) {
        if (!isWorkingAt(time.now())) {
            throw new IllegalStateException(name() + " не на смене");
        }
        time.pass(travelTime(warehouse, order.address()));
        order.markDelivered();
        time.pass(wayBackTime(warehouse, order.address()));
        freeFrom = time.now();
    }
}
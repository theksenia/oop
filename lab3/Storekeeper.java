package delivery;

/** Кладовщик собирает заказы. */
public final class Storekeeper extends Worker {

    public Storekeeper(String name) {
        super(name);
    }

    public void collect(Order order, Time time) {
        if (!isWorkingAt(time.now())) {
            throw new IllegalStateException(name() + " не на смене");
        }
        time.pass(order.itemCount() * Warehouse.PACKING_SECONDS);
        order.markCollected();
    }
}
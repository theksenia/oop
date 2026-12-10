package delivery;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Склад: хранит товар, делает заявки поставщику, принимает заказы и назначает работников. */
public final class Warehouse {

    public static final double PACKING_SECONDS = 45;

    private final String name;
    private final Location location;
    private final Supplier supplier;
    private final Time time;
    private final Map<Product, Integer> stock = new LinkedHashMap<>();
    private final List<Worker> workers = new ArrayList<>();
    private final List<Order> orders = new ArrayList<>();
    private long nextOrderId = 1;

    public Warehouse(String name, Location location, Supplier supplier, Time time) {
        this.name = name;
        this.location = location;
        this.supplier = supplier;
        this.time = time;
    }

    public String name() {
        return name;
    }

    public Location location() {
        return location;
    }

    public Time time() {
        return time;
    }

    public int stockOf(Product product) {
        return stock.getOrDefault(product, 0);
    }

    public List<Worker> workers() {
        return Collections.unmodifiableList(workers);
    }

    public List<Order> orders() {
        return Collections.unmodifiableList(orders);
    }

    public Map<Product, Integer> restock(Map<Product, Integer> request) {
        Map<Product, Integer> delivered = supplier.deliver(request);
        delivered.forEach((product, quantity) -> stock.merge(product, quantity, Integer::sum));
        return delivered;
    }

    public void hire(Worker worker) {
        if (workers.contains(worker)) {
            throw new IllegalArgumentException(worker.name() + " уже работает здесь");
        }
        workers.add(worker);
    }

    public Order acceptOrder(User user, Map<Product, Integer> wanted) {
        Order order = new Order(nextOrderId++, user, wanted);
        for (Map.Entry<Product, Integer> entry : wanted.entrySet()) {
            int have = stockOf(entry.getKey());
            int taken = Math.min(entry.getValue(), have);
            if (taken > 0) {
                order.addItem(entry.getKey(), taken);
                stock.put(entry.getKey(), have - taken);
            }
        }
        orders.add(order);
        if (order.itemCount() == 0) {
            order.cancel();
        } else {
            order.markAccepted();
        }
        return order;
    }

    public void process(Order order) {
        Storekeeper storekeeper = freeStorekeeper();
        storekeeper.collect(order, time);

        Courier courier = freeCourier();
        order.markHandedToCourier();
        courier.deliver(order, location, time);
    }

    private Storekeeper freeStorekeeper() {
        for (Worker worker : workers) {
            if (worker instanceof Storekeeper && worker.isWorkingAt(time.now())) {
                return (Storekeeper) worker;
            }
        }
        throw new IllegalStateException("На складе нет свободного кладовщика");
    }

    private Courier freeCourier() {
        for (Worker worker : workers) {
            if (worker instanceof Courier && ((Courier) worker).isFreeAt(time.now())) {
                return (Courier) worker;
            }
        }
        throw new IllegalStateException("На складе нет свободного курьера");
    }

    @Override
    public String toString() {
        return "Склад \"" + name + "\" " + location;
    }
}
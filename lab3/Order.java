package delivery;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
  Заказ. В requested то, что просил пользователь, в items то,
  что реально нашлось на складе.
 */
public final class Order {

    private final long id;
    private final User user;
    private final Map<Product, Integer> requested;
    private final Map<Product, Integer> items = new LinkedHashMap<>();
    private OrderStatus status = OrderStatus.NEW;

    Order(long id, User user, Map<Product, Integer> requested) {
        if (user == null) {
            throw new IllegalArgumentException("У заказа должен быть пользователь");
        }
        if (requested == null || requested.isEmpty()) {
            throw new IllegalArgumentException("Пустой заказ нельзя принять");
        }
        this.id = id;
        this.user = user;
        this.requested = new LinkedHashMap<>(requested);
    }

    public long id() {
        return id;
    }

    public User user() {
        return user;
    }

    public Location address() {
        return user.address();
    }

    public Map<Product, Integer> requested() {
        return Collections.unmodifiableMap(requested);
    }

    public Map<Product, Integer> items() {
        return Collections.unmodifiableMap(items);
    }

    public OrderStatus status() {
        return status;
    }

    public int itemCount() {
        return items.size();
    }

    public boolean isPartial() {
        if (items.isEmpty()) {
            return false;
        }
        for (Map.Entry<Product, Integer> entry : requested.entrySet()) {
            if (items.getOrDefault(entry.getKey(), 0) < entry.getValue()) {
                return true;
            }
        }
        return false;
    }

    void addItem(Product product, int quantity) {
        items.merge(product, quantity, Integer::sum);
    }

    void markAccepted() {
        status = OrderStatus.ACCEPTED;
    }

    void markCollected() {
        if (status != OrderStatus.ACCEPTED) {
            throw new IllegalStateException("Собрать можно только принятый заказ");
        }
        status = OrderStatus.COLLECTED;
    }

    void markHandedToCourier() {
        if (status != OrderStatus.COLLECTED) {
            throw new IllegalStateException("Курьеру отдают только собранный заказ");
        }
        status = OrderStatus.IN_DELIVERY;
    }

    void markDelivered() {
        if (status != OrderStatus.IN_DELIVERY) {
            throw new IllegalStateException("Доставить можно только заказ в доставке");
        }
        status = OrderStatus.DELIVERED;
    }

    void cancel() {
        status = OrderStatus.CANCELLED;
    }

    @Override
    public String toString() {
        return "Заказ №" + id + " для " + user.name() + " (" + status.label() + ")";
    }
}
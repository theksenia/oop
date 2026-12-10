package delivery;

import java.util.Map;

/** Пользователь: регистрируется с адресом и делает заказы. */
public final class User {

    private final String name;
    private final Location address;

    public User(String name, Location address) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("У пользователя должно быть имя");
        }
        if (address == null) {
            throw new IllegalArgumentException("У пользователя должен быть адрес");
        }
        this.name = name;
        this.address = address;
    }

    public String name() {
        return name;
    }

    public Location address() {
        return address;
    }

    public Order createOrder(Warehouse warehouse, Map<Product, Integer> wanted) {
        return warehouse.acceptOrder(this, wanted);
    }

    @Override
    public String toString() {
        return name + ", " + address;
    }
}
package delivery;

import java.util.LinkedHashMap;
import java.util.Map;

/** Поставщик привозит товар на склад: сколько у него есть, столько и везёт. */
public final class Supplier {

    private final String name;
    private final Map<Product, Integer> available = new LinkedHashMap<>();

    public Supplier(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("У поставщика должно быть имя");
        }
        this.name = name;
    }

    public String name() {
        return name;
    }

    public void store(Product product, int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Количество не может быть отрицательным");
        }
        available.merge(product, quantity, Integer::sum);
    }

    public Map<Product, Integer> deliver(Map<Product, Integer> request) {
        Map<Product, Integer> delivered = new LinkedHashMap<>();
        for (Map.Entry<Product, Integer> entry : request.entrySet()) {
            int wanted = entry.getValue();
            if (wanted <= 0) {
                throw new IllegalArgumentException("В заявке должно быть положительное количество");
            }
            int have = available.getOrDefault(entry.getKey(), 0);
            int taken = Math.min(wanted, have);
            if (taken > 0) {
                available.put(entry.getKey(), have - taken);
                delivered.put(entry.getKey(), taken);
            }
        }
        return delivered;
    }
}
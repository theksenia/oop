package delivery;

import java.util.Map;

/** Демонстрация работы модели. проверки на assert. */
public final class Demo {

    public static void main(String[] args) {
        Time time = new Time();
        Supplier supplier = new Supplier("Молочная ферма");
        Product milk = new Product("Молоко");
        Product bread = new Product("Хлеб");

        supplier.store(milk, 4);
        supplier.store(bread, 20);

        Warehouse warehouse = new Warehouse("Центральный", new Location(10, 10), supplier, time);

        // Склад просил 10 молока, но у поставщика его только 4.
        Map<Product, Integer> delivered = warehouse.restock(Map.of(milk, 10, bread, 10));
        assert delivered.get(milk) == 4;
        assert delivered.get(bread) == 10;
        assert warehouse.stockOf(milk) == 4;
        assert warehouse.stockOf(bread) == 10;

        // Больше молока у поставщика нет.
        assert warehouse.restock(Map.of(milk, 5)).isEmpty();

        Storekeeper petr = new Storekeeper("Пётр");
        Courier vasya = new Courier("Вася");
        warehouse.hire(petr);
        warehouse.hire(vasya);

        // Работники сами решают, на сколько часов взять смену
        petr.startShift(time.now(), 2);
        assert !vasya.isFreeAt(time.now());

        User anna = new User("Анна", new Location(13, 14));
        Order order = anna.createOrder(warehouse, Map.of(milk, 6, bread, 2));

        assert order.requested().get(milk) == 6;
        assert order.items().get(milk) == 4;
        assert order.items().get(bread) == 2;
        assert order.isPartial();
        assert warehouse.stockOf(milk) == 0;
        assert warehouse.stockOf(bread) == 8;

        // Заказ целиком из отсутствующего товара отменяется сразу.
        Order empty = anna.createOrder(warehouse, Map.of(new Product("Икра"), 1));
        assert empty.status() == OrderStatus.CANCELLED;

        vasya.startShift(time.now(), 4);

        double start = time.now();
        warehouse.process(order);
        assert order.status() == OrderStatus.DELIVERED;

        double packing = order.itemCount() * Warehouse.PACKING_SECONDS;
        double there = Courier.travelTime(warehouse.location(), anna.address());
        double back = Courier.wayBackTime(warehouse.location(), anna.address());
        assert packing == 90;
        assert there == 60 + 5 * 30 + 60;
        assert back == 150;
        assert time.now() - start == packing + there + back;

        // Пока курьер не вернулся, новый заказ на него не повесить.
        assert !vasya.isFreeAt(time.now() - 1);
        assert vasya.isFreeAt(time.now());

        // Конец смены: два часа по 300 рублей
        double money = petr.finishShift(petr.shift().end());
        assert money == 2 * Worker.RATE_PER_HOUR;
        assert petr.shift() == null;
        assert petr.completedShifts().size() == 1;

        // Ушёл раньше — платят только за отработанное время.
        Courier igor = new Courier("Игорь");
        warehouse.hire(igor);
        igor.startShift(time.now(), 8);
        assert igor.finishShift(time.now() + 1800) == 150;

        // Пока смена идёт, вторую взять нельзя; после окончания — можно.
        boolean secondShiftRejected = false;
        try {
            vasya.startShift(time.now(), 1);
        } catch (IllegalStateException expected) {
            secondShiftRejected = true;
        }
        assert secondShiftRejected;
        assert petr.startShift(time.now(), 1) != null;

        boolean doubleHireRejected = false;
        try {
            warehouse.hire(vasya);
        } catch (IllegalArgumentException expected) {
            doubleHireRejected = true;
        }
        assert doubleHireRejected;

        System.out.println("Все проверки прошли.");
        System.out.println(order + ", собрано " + order.items()
                + ", кладовщик получил " + money + " руб.");
    }
}
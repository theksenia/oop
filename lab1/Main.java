public class Main {
    public static void main(String[] args) {
        Shipment shipment = new Shipment("TRK001", "Москва, ул. Ленина 1", "принято");
        PostalItem postalItem = new PostalItem("TRK002", "СПб, Невский 2", "в пути", "123456", 3000, "заказное");
        Parcel parcel = new Parcel("TRK003", "Казань, ул. Баумана 3", "принято", "420111", 8000, "обычное", 2.5, true,
                0);
        Shipment items[] = { shipment, postalItem, parcel };
        for (Shipment s : items) {
            System.out.println(s.getInfo());
            System.out.println();
        }
        System.out.println("методы Parcel");

        // advanceStatus — переводит принято → в пути
        boolean moved = parcel.advanceStatus(); // of shipment
        System.out.println("Продвинули статус: " + moved + ", новый статус: " + parcel.getStatus());

        // isHeavy, isValuable — предикаты
        System.out.println("Тяжёлая (>" + "10 кг)? " + parcel.isHeavy());
        System.out.println("Ценная (>5000 ₽)? " + parcel.isValuable());

        // calculateInsurance — унаследован из PostalItem
        System.out.println("Страховка: " + parcel.calculateInsurance() + " рублей");

        // applyCashOnDelivery — устанавливаем платёж
        boolean applied = parcel.applyCashOnDelivery(5000);
        System.out.println("Наложенный платёж 5000 применён? " + applied
                + ", теперь: " + parcel.getCashOnDelivery() + " рублей");

        // Попытка больше объявленной ценности — должна вернуть false
        boolean tooMuch = parcel.applyCashOnDelivery(20000);
        System.out.println("Платёж 20000 применён? " + tooMuch
                + " (должно быть false, ценность=8000)");

        // calculateShippingCost — вычисление на основе состояния
        System.out.println("Стоимость доставки: " + parcel.calculateShippingCost() + " рублей");

        System.out.println("\nПроверка инвариантов");

        // 1. Пустой трек-номер — должен упасть
        try {
            Shipment bad = new Shipment(null, "Москва", "принято");
            System.out.println("Создался (ПЛОХО): " + bad.getInfo());
        } catch (IllegalArgumentException e) {
            System.out.println("Поймали: " + e.getMessage());
        }

        // 2. Невалидный статус
        try {
            Shipment bad2 = new Shipment("TRK999", "СПб", "летит в космос");
        } catch (IllegalArgumentException e) {
            System.out.println("Поймали: " + e.getMessage());
        }

        // 3. Плохой индекс (не 6 цифр)
        try {
            parcel.setPostcode("abc");
        } catch (IllegalArgumentException e) {
            System.out.println("Поймали: " + e.getMessage());
        }

        // 4. Отрицательный вес
        try {
            parcel.setWeightKg(-1);
        } catch (IllegalArgumentException e) {
            System.out.println("Поймали: " + e.getMessage());
        }

        System.out.println("\nПобеда.");
    }
}

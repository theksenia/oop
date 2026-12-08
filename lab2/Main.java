public class Main {
    public static void main(String[] args) {
        //бюджет — сколько стоит сама реклама, без доп расходов
        System.out.println(" Клиент 1: телевизионная реклама");
        AdvertisementFactory tvFactory = new TVFactory(
                "Первый канал", "RU", 0.1,
                "Первый", "20:00", 5);
        AdvertisingAgency client1 = new AdvertisingAgency("ООО Ромашка", tvFactory);
        client1.orderAdvertisement("Сок Добрый", "взрослые 25-45", 50_000);
        client1.orderAdvertisement("Кефир Весёлый", "взрослые 18-35", 30_000);
        client1.printReport();
        System.out.println();

        System.out.println("Клиент 2: интернет-реклама (та же Agency, другая фабрика)");
        AdvertisementFactory internetFactory = new InternetFactory(
                "Digital Media", "RU", 0.15,
                "VK", 500_000, 2.5);
        AdvertisingAgency client2 = new AdvertisingAgency("ИП Иванов", internetFactory);
        client2.orderAdvertisement("Курс по Java", "студенты и IT", 80_000);
        client2.orderAdvertisement("Доставка еды", "город Москва", 40_000);
        client2.printReport();
        System.out.println();

        System.out.println("Клиент 3: печатная реклама");
        AdvertisementFactory printFactory = new PrintFactory(
                "Пресса Сервис", "RU", 0.08,
                "Коммерсантъ", 100_000, 1);
        AdvertisingAgency client3 = new AdvertisingAgency("АО Книга", printFactory);
        client3.orderAdvertisement("Новый роман", "любители чтения", 60_000);
        client3.printReport();
        System.out.println();

        // Демонстрация: та же фабрика может создавать сколько угодно реклам
        System.out.println("Демонстрация: одна фабрика - много реклам");
        Advertisement ad = internetFactory.createAdvertisement("Акция", "все", 10_000);
        System.out.println(ad.getInfo());
        System.out.println("Стоимость: " + ad.calculateCost() + " руб.");

        // Проверка полиморфизма: тип Advertisement, но внутри разные классы
        System.out.println();
        System.out.println("Проверка: клиент не знает конкретный класс");
        System.out.println("Тип клиента 1: " + client1.getFactory().getClass().getSimpleName());
        System.out.println("Тип клиента 2: " + client2.getFactory().getClass().getSimpleName());
        System.out.println("Тип клиента 3: " + client3.getFactory().getClass().getSimpleName());
    }
}
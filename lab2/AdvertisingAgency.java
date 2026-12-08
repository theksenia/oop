import java.util.ArrayList;
import java.util.List;

public class AdvertisingAgency {
    private String name;                          // название клиента
    private AdvertisementFactory factory;         // фабрика, через которую создаём рекламу
    private List<Advertisement> campaigns;        // созданные рекламы

    public AdvertisingAgency(String name, AdvertisementFactory factory) {
        setName(name);
        setFactory(factory);
        this.campaigns = new ArrayList<>();
    }

    public String getName() { return name; }
    public AdvertisementFactory getFactory() { return factory; }
    public List<Advertisement> getCampaigns() { return campaigns; }

    public void setName(String name) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Название клиента не может быть пустым");
        this.name = name;
    }

    public void setFactory(AdvertisementFactory factory) {
        if (factory == null)
            throw new IllegalArgumentException("Фабрика не может быть null");
        this.factory = factory;
    }

    // Собственные методы

    // Клиент не знает, какой конкретно класс рекламы создастся
    // Он просто просит фабрику — вот суть паттерна
    public Advertisement orderAdvertisement(String title, String audience, double budget) {
        Advertisement ad = factory.createAdvertisement(title, audience, budget);
        campaigns.add(ad);
        return ad;
    }

    public double calculateTotalCost() {
        double total = 0;
        for (Advertisement ad : campaigns) {
            total += ad.calculateCost();
        }
        return total;
    }

    public int countCampaigns() {
        return campaigns.size();
    }

    public void printReport() {
        System.out.println("=== Клиент: " + name + " ===");
        System.out.println("Агентство: " + factory.describeFactory());
        System.out.println("Кампаний: " + countCampaigns());
        for (Advertisement ad : campaigns) {
            System.out.println("  - " + ad.getInfo());
        }
        System.out.println("Итого затрат: " + calculateTotalCost() + " руб.");
    }
}

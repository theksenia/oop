public class PrintFactory extends AdvertisementFactory {
    private String defaultNewspaper;  // издание по умолчанию
    private int defaultCirculation;   // тираж по умолчанию
    private int defaultPage;          // страница по умолчанию

    public PrintFactory(String agencyName, String country, double baseRate,
                        String defaultNewspaper, int defaultCirculation, int defaultPage) {
        super(agencyName, country, baseRate);
        setDefaultNewspaper(defaultNewspaper);
        setDefaultCirculation(defaultCirculation);
        setDefaultPage(defaultPage);
    }

    public String getDefaultNewspaper() { return defaultNewspaper; }
    public int getDefaultCirculation() { return defaultCirculation; }
    public int getDefaultPage() { return defaultPage; }

    public void setDefaultNewspaper(String defaultNewspaper) {
        if (defaultNewspaper == null || defaultNewspaper.isBlank())
            throw new IllegalArgumentException("Издание не может быть пустым");
        this.defaultNewspaper = defaultNewspaper;
    }

    public void setDefaultCirculation(int defaultCirculation) {
        if (defaultCirculation <= 0)
            throw new IllegalArgumentException("Тираж должен быть больше нуля");
        this.defaultCirculation = defaultCirculation;
    }

    public void setDefaultPage(int defaultPage) {
        if (defaultPage <= 0)
            throw new IllegalArgumentException("Страница должна быть больше нуля");
        this.defaultPage = defaultPage;
    }

    // Собственные методы

    @Override
    public Advertisement createAdvertisement(String title, String audience, double budget) {
        return new PrintAdvertisement(title, audience, budget,
                defaultNewspaper, defaultCirculation, defaultPage);
    }

    public boolean isFrontPage() {
        return defaultPage == 1;
    }

    public int estimateReaders() {
        return defaultCirculation / 3;
    }
}
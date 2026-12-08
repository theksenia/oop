public class InternetFactory extends AdvertisementFactory {
    private String defaultPlatform;  // платформа по умолчанию
    private int defaultImpressions;  // показов по умолчанию
    private double defaultCpc;       // CPC по умолчанию

    public InternetFactory(String agencyName, String country, double baseRate,
                           String defaultPlatform, int defaultImpressions, double defaultCpc) {
        super(agencyName, country, baseRate);
        setDefaultPlatform(defaultPlatform);
        setDefaultImpressions(defaultImpressions);
        setDefaultCpc(defaultCpc);
    }

    public String getDefaultPlatform() { return defaultPlatform; }
    public int getDefaultImpressions() { return defaultImpressions; }
    public double getDefaultCpc() { return defaultCpc; }

    public void setDefaultPlatform(String defaultPlatform) {
        if (defaultPlatform == null || defaultPlatform.isBlank())
            throw new IllegalArgumentException("Платформа не может быть пустой");
        this.defaultPlatform = defaultPlatform;
    }

    public void setDefaultImpressions(int defaultImpressions) {
        if (defaultImpressions < 0)
            throw new IllegalArgumentException("Показы не могут быть отрицательными");
        this.defaultImpressions = defaultImpressions;
    }

    public void setDefaultCpc(double defaultCpc) {
        if (defaultCpc < 0)
            throw new IllegalArgumentException("CPC не может быть отрицательным");
        this.defaultCpc = defaultCpc;
    }

    // Собственные методы

    @Override
    public Advertisement createAdvertisement(String title, String audience, double budget) {
        return new InternetAdvertisement(title, audience, budget,
                defaultPlatform, defaultImpressions, defaultCpc);
    }

    public int estimateClicks() {
        return (int) (defaultImpressions * 0.02);
    }

    public boolean isHighTraffic() {
        return defaultImpressions > 1_000_000;
    }
}
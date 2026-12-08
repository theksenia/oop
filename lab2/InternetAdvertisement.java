public class InternetAdvertisement extends Advertisement {
    private String platform;   // платформа: Instagram, VK, Яндекс
    private int impressions;   // количество показов
    private double cpc;        // цена за клик

    public InternetAdvertisement(String title, String targetAudience, double budget,
                                 String platform, int impressions, double cpc) {
        super(title, targetAudience, budget);
        setPlatform(platform);
        setImpressions(impressions);
        setCpc(cpc);
    }

    public String getPlatform() { return platform; }
    public int getImpressions() { return impressions; }
    public double getCpc() { return cpc; }

    public void setPlatform(String platform) {
        if (platform == null || platform.isBlank())
            throw new IllegalArgumentException("Платформа не может быть пустой");
        this.platform = platform;
    }

    public void setImpressions(int impressions) {
        if (impressions < 0)
            throw new IllegalArgumentException("Число показов не может быть отрицательным");
        this.impressions = impressions;
    }

    public void setCpc(double cpc) {
        if (cpc < 0)
            throw new IllegalArgumentException("CPC не может быть отрицательным");
        this.cpc = cpc;
    }

    // Собственные методы

    @Override
    public double calculateCost() {
        return getBudget() + impressions * 0.05 + cpc * 100;
    }

    public int estimateClicks() {
        return (int) (impressions * 0.02); // ~2% CTR
    }

    public boolean isHighTraffic() {
        return impressions > 1_000_000;
    }

    @Override
    public String getInfo() {
        return super.getInfo() + ", платформа=" + platform
                + ", показов=" + impressions + ", CPC=" + cpc;
    }
}
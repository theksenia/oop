public abstract class AdvertisementFactory {
    private String agencyName;   // название агентства
    private String country;      // страна
    private double baseRate;     // базовая ставка

    public AdvertisementFactory(String agencyName, String country, double baseRate) {
        setAgencyName(agencyName);
        setCountry(country);
        setBaseRate(baseRate);
    }

    public String getAgencyName() { return agencyName; }
    public String getCountry() { return country; }
    public double getBaseRate() { return baseRate; }

    public void setAgencyName(String agencyName) {
        if (agencyName == null || agencyName.isBlank())
            throw new IllegalArgumentException("Название агентства не может быть пустым");
        this.agencyName = agencyName;
    }

    public void setCountry(String country) {
        if (country == null || country.isBlank())
            throw new IllegalArgumentException("Страна не может быть пустой");
        this.country = country;
    }

    public void setBaseRate(double baseRate) {
        if (baseRate < 0)
            throw new IllegalArgumentException("Ставка не может быть отрицательной");
        this.baseRate = baseRate;
    }

    // Собственные методы

    public abstract Advertisement createAdvertisement(String title, String audience, double budget);

    public double calculateCommission(double budget) {
        return budget * baseRate;
    }

    public String describeFactory() {
        return "Агентство \"" + agencyName + "\" (" + country + "), ставка=" + baseRate;
    }

    public boolean isInternational() {
        return !"RU".equalsIgnoreCase(country);
    }
}
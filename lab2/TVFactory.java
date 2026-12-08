public class TVFactory extends AdvertisementFactory {
    private String defaultChannel;   // канал по умолчанию
    private String defaultAirTime;   // время эфира по умолчанию
    private int defaultSpots;        // показов по умолчанию

    public TVFactory(String agencyName, String country, double baseRate,
                     String defaultChannel, String defaultAirTime, int defaultSpots) {
        super(agencyName, country, baseRate);
        setDefaultChannel(defaultChannel);
        setDefaultAirTime(defaultAirTime);
        setDefaultSpots(defaultSpots);
    }

    public String getDefaultChannel() { return defaultChannel; }
    public String getDefaultAirTime() { return defaultAirTime; }
    public int getDefaultSpots() { return defaultSpots; }

    public void setDefaultChannel(String defaultChannel) {
        if (defaultChannel == null || defaultChannel.isBlank())
            throw new IllegalArgumentException("Канал не может быть пустым");
        this.defaultChannel = defaultChannel;
    }

    public void setDefaultAirTime(String defaultAirTime) {
        if (defaultAirTime == null || defaultAirTime.isBlank())
            throw new IllegalArgumentException("Время эфира не может быть пустым");
        this.defaultAirTime = defaultAirTime;
    }

    public void setDefaultSpots(int defaultSpots) {
        if (defaultSpots <= 0)
            throw new IllegalArgumentException("Число показов должно быть больше нуля");
        this.defaultSpots = defaultSpots;
    }

    //Собственные методы

    @Override
    public Advertisement createAdvertisement(String title, String audience, double budget) {
        return new TVAdvertisement(title, audience, budget,
                defaultChannel, defaultAirTime, defaultSpots);
    }

    public boolean isPrimeTime() {
        return "19:00".equals(defaultAirTime) || "20:00".equals(defaultAirTime);
    }

    public int estimateReach(int spots) {
        return spots * 500_000;
    }
}
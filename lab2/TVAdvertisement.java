public class TVAdvertisement extends Advertisement {
    private String channel;    // название канала
    private String airTime;    // время эфира, например "19:00"
    private int spotsCount;    // количество показов

    public TVAdvertisement(String title, String targetAudience, double budget,
                           String channel, String airTime, int spotsCount) {
        super(title, targetAudience, budget);
        setChannel(channel);
        setAirTime(airTime);
        setSpotsCount(spotsCount);
    }

    public String getChannel() { return channel; }
    public String getAirTime() { return airTime; }
    public int getSpotsCount() { return spotsCount; }

    public void setChannel(String channel) {
        if (channel == null || channel.isBlank())
            throw new IllegalArgumentException("Канал не может быть пустым");
        this.channel = channel;
    }

    public void setAirTime(String airTime) {
        if (airTime == null || airTime.isBlank())
            throw new IllegalArgumentException("Время эфира не может быть пустым");
        this.airTime = airTime;
    }

    public void setSpotsCount(int spotsCount) {
        if (spotsCount <= 0)
            throw new IllegalArgumentException("Количество показов должно быть больше нуля");
        this.spotsCount = spotsCount;
    }

    // Собственные методы

    @Override
    public double calculateCost() {
        return getBudget() + spotsCount * 15000 + (isPrimeTime() ? 30000 : 0);
    }

    public boolean isPrimeTime() {
        return "19:00".equals(airTime) || "20:00".equals(airTime) || "21:00".equals(airTime);
    }

    public String getChannelInfo() {
        return "канал=" + channel + ", время=" + airTime + ", показов=" + spotsCount;
    }

    @Override
    public String getInfo() {
        return super.getInfo() + ", " + getChannelInfo();
    }
}
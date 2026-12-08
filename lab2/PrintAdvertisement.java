public class PrintAdvertisement extends Advertisement {
    private String newspaper;  // название издания
    private int circulation;   // тираж
    private int pageNumber;    // номер страницы

    public PrintAdvertisement(String title, String targetAudience, double budget,
                              String newspaper, int circulation, int pageNumber) {
        super(title, targetAudience, budget);
        setNewspaper(newspaper);
        setCirculation(circulation);
        setPageNumber(pageNumber);
    }

    public String getNewspaper() { return newspaper; }
    public int getCirculation() { return circulation; }
    public int getPageNumber() { return pageNumber; }

    public void setNewspaper(String newspaper) {
        if (newspaper == null || newspaper.isBlank())
            throw new IllegalArgumentException("Название издания не может быть пустым");
        this.newspaper = newspaper;
    }

    public void setCirculation(int circulation) {
        if (circulation <= 0)
            throw new IllegalArgumentException("Тираж должен быть больше нуля");
        this.circulation = circulation;
    }

    public void setPageNumber(int pageNumber) {
        if (pageNumber <= 0)
            throw new IllegalArgumentException("Номер страницы должен быть больше нуля");
        this.pageNumber = pageNumber;
    }

    // --- Собственные методы ---

    @Override
    public double calculateCost() {
        return getBudget() + circulation * 0.01 + (isFrontPage() ? 50000 : 0);
    }

    public boolean isFrontPage() {
        return pageNumber == 1;
    }

    public String getPrintInfo() {
        return "издание=" + newspaper + ", тираж=" + circulation + ", страница=" + pageNumber;
    }

    @Override
    public String getInfo() {
        return super.getInfo() + ", " + getPrintInfo();
    }
}
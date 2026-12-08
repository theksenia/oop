public class Advertisement {
    private String title;           // название рекламы
    private String targetAudience;  // целевая аудитория
    private double budget;          // бюджет

    public Advertisement(String title, String targetAudience, double budget) {
        setTitle(title);
        setTargetAudience(targetAudience);
        setBudget(budget);
    }

    public String getTitle() { return title; }
    public String getTargetAudience() { return targetAudience; }
    public double getBudget() { return budget; }

    public void setTitle(String title) {
        if (title == null || title.isBlank())
            throw new IllegalArgumentException("Название не может быть пустым");
        this.title = title;
    }

    public void setTargetAudience(String targetAudience) {
        if (targetAudience == null || targetAudience.isBlank())
            throw new IllegalArgumentException("Целевая аудитория не может быть пустой");
        this.targetAudience = targetAudience;
    }

    public void setBudget(double budget) {
        if (budget < 0)
            throw new IllegalArgumentException("Бюджет не может быть отрицательным");
        this.budget = budget;
    }

    // Собственные методы (не геттеры/сеттеры)

    public double calculateCost() {
        return budget * 1.1;  // базовая наценка агентства 10%
    }

    public boolean isExpensive() {
        return budget > 100_000;
    }

    public String describeAudience() {
        return "Реклама \"" + title + "\" нацелена на: " + targetAudience;
    }

    public String getInfo() {
        return "Реклама: " + title + ", ЦА=" + targetAudience + ", бюджет=" + budget;
    }
}
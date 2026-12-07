public class Parcel extends PostalItem {
    private double weightKg; // вес
    private boolean fragile; // хрупкость
    private double cashOnDelivery; // сумма наложенного платежа
    private static final double HEAVY_POST = 10;

    public Parcel(String trackNumber, String recipientAddress, String status, String postcode, int declaredValue,
            String deliveryMethod, double weightKg, boolean fragile, double cashOnDelivery) {
        super(trackNumber, recipientAddress, status, postcode, declaredValue, deliveryMethod);
        setWeightKg(weightKg);
        setFragile(fragile);
        setCashOnDelivery(cashOnDelivery);
    }

    public double getWeightKg() {
        return weightKg;
    }

    public boolean isFragile() {
        return fragile;
    }

    public double getCashOnDelivery() {
        return cashOnDelivery;
    }

    public void setWeightKg(double weightKg) {
        if (weightKg <= 0) {
            throw new IllegalArgumentException("Вес должен быть больше нуля");
        }
        this.weightKg = weightKg;
    }

    public void setFragile(boolean fragile) {
        this.fragile = fragile;
    }

    public void setCashOnDelivery(double cashOnDelivery) {
        if (cashOnDelivery < 0) {
            throw new IllegalArgumentException("Стоимость наложенного платежа должна быть неотрицательной");
        }
        this.cashOnDelivery = cashOnDelivery;
    }

    public boolean isHeavy() {
        return weightKg > HEAVY_POST;
    }

    public double calculateShippingCost() {
        return 200 + weightKg * 50 + (fragile ? 100 : 0) + cashOnDelivery * 0.02;
    }

    public boolean applyCashOnDelivery(double amount) {
        if (amount < 0) {
            return false;
        }
        if (amount > getDeclaredValue()) {
            return false;
        }
        setCashOnDelivery(amount);
        return true;
    }

    @Override
    public String getInfo() {
        return super.getInfo() + ", вес=" + weightKg +
                ", хрупкость=" + (fragile ? "да" : "нет")
                + ", сумма наложенного платежа=" + cashOnDelivery;
    }
}

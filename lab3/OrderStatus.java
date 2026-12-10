package delivery;

/** Состояния заказа по ходу его жизни. */
public enum OrderStatus {
    NEW("создан"),
    ACCEPTED("принят складом"),
    COLLECTED("собран"),
    IN_DELIVERY("в доставке"),
    DELIVERED("доставлен"),
    CANCELLED("отменён");

    private final String label;

    OrderStatus(String label) {
        this.label = label;
    }

    public String label() {
        return label;
    }
}
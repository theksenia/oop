public class Shipment { // доступен из других файлов. будем исп в меин
    private String trackNumber;  //трек-номер
    private String recipientAddress; //адрес получателя
    private String status;   //статус

    private static final String[] ALLOWED_STATUSES = {
            "принято", "в пути", "доставлено", "возврат"
    };

    public Shipment(String trackNumber, String recipientAddress, String status) {
        setTrackNumber(trackNumber);
        setRecipientAddress(recipientAddress);
        setStatus(status);
    }

    public String getTrackNumber() {
        return trackNumber;
    }

    public String getRecipientAddress() {
        return recipientAddress;
    }

    public String getStatus() {
        return status;
    }

    public void setTrackNumber(String trackNumber) {
        if (trackNumber == null || trackNumber.isBlank()) { // пустая ли(пробелы переносы не в счет)
            throw new IllegalArgumentException("Трек-номер не может быть пустым");
        }
        this.trackNumber = trackNumber;
    }

    public void setRecipientAddress(String recipientAddress) {
        if (recipientAddress == null || recipientAddress.isBlank()) {
            throw new IllegalArgumentException("Адрес получателя не может быть пустым");
        }
        this.recipientAddress = recipientAddress;
    }

    public void setStatus(String status) {
        if (status == null || status.isBlank()) {
            throw new IllegalArgumentException("Статус не может быть пустым");
        }
        for (String allowed : ALLOWED_STATUSES) {
            if (allowed.equals(status)) {
                this.status = status;
                return; // вышли из метода
            }
        }
        throw new IllegalArgumentException("Недопустимый статус: " + status);
    }

    public boolean isDelivered() {
        return "доставлено".equals(status);
    }

    public boolean advanceStatus() {
        if ("принято".equals(status)) {
            this.status = "в пути";
            return true;
        }
        if ("в пути".equals(status)) {
            this.status = "доставлено";
            return true;
        }
        return false;
    }

    public boolean canBeCancelled() {
        return "принято".equals(status) || "в пути".equals(status);
    }

    public String cancellationNote() {
        if ("доставлено".equals(status))
            return "Отмена невозможна: отправление уже доставлено";
        if ("возврат".equals(status))
            return "Отмена невозможна: отправление в возврате";
        if ("в пути".equals(status))
            return "Отмена платная, штраф 500 руб.";
        return "Отмена бесплатна";
    }

    public String getInfo() {
        return "Отправление: трек=" + trackNumber + ", адрес=" + recipientAddress
                + ", статус=" + status;
    }
}

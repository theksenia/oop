public class PostalItem extends Shipment {
    private String postcode; // индекс получателя
    private double declaredValue; // ценность
    private String deliveryMethod; // способ доставки

    private static final int VALUABLE_THRESHOLD = 5000;
    private static final String[] ALLOWED_DELIVERY_METHODS = {
            "обычное", "заказное", "с уведомлением"
    };

    public PostalItem(String trackNumber, String recipientAddress, String status, String postcode, int declaredValue,
            String deliveryMethod) {
        super(trackNumber, recipientAddress, status);
        setPostcode(postcode);
        setDeclaredValue(declaredValue);
        setDeliveryMethod(deliveryMethod);
    }

    public String getPostcode() {
        return postcode;
    }

    public double getDeclaredValue() {
        return declaredValue;
    }

    public String getDeliveryMethod() {
        return deliveryMethod;
    }

    public void setPostcode(String postcode) {
        if (postcode == null || postcode.isBlank()) {
            throw new IllegalArgumentException("Почтовый индекс не может быть пустым");
        }
        if (postcode.length() != 6)
            throw new IllegalArgumentException("Требуется ровно 6 цифр");
        for (int i = 0; i < postcode.length(); i++) {
            if (!Character.isDigit(postcode.charAt(i))) {
                throw new IllegalArgumentException("Все символы должны быть цифрами");
            }
        }
        this.postcode = postcode;
    }

    public void setDeclaredValue(int declaredValue) {
        if (declaredValue < 0) {
            throw new IllegalArgumentException("Оценочная стоимость не может быть отрицательной");
        }
        this.declaredValue = declaredValue;
    }

    public void setDeliveryMethod(String deliveryMethod) {
        if (deliveryMethod == null || deliveryMethod.isBlank())
            throw new IllegalArgumentException("Метод доставки не может быть пустым");
        for (String a : ALLOWED_DELIVERY_METHODS) {
            if (a.equals(deliveryMethod)) {
                this.deliveryMethod = deliveryMethod;
                return;
            }
        }
        throw new IllegalArgumentException("Недопустимый способ доставки: " + deliveryMethod);
    }

    public double calculateInsurance(){ //страховой сбор — 4%
        return (double) Math.round(declaredValue * 0.04);
    }

    public boolean isValuable(){  //ценный ли груз
        return declaredValue>=VALUABLE_THRESHOLD;
    }

    public boolean makeRegistered(){  //«обычное» в «заказное»
        if("обычное".equals(deliveryMethod)){
            setDeliveryMethod("заказное");
            return true;
        }
        return false;
    }


    @Override
    public String getInfo() {
        return super.getInfo() + ", индекс получателя=" + postcode + ", ценность=" + declaredValue
                + ", способ доставки=" + deliveryMethod;
    }

}

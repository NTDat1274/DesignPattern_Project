public class CreditCardPayment implements PaymentStrategy {
    private String cardNumber;
    private String cardHolder;

    public CreditCardPayment(String cardNumber, String cardHolder) {
        this.cardNumber = cardNumber;
        this.cardHolder = cardHolder;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Thanh toán bằng thẻ tín dụng: " + String.format("%.0f", amount) + " VND");
        System.out.println("Thẻ: **** **** **** " + cardNumber.substring(cardNumber.length() - 4));
        System.out.println("Chủ thẻ: " + cardHolder);
    }

    @Override
    public String getPaymentMethod() {
        return "Thẻ tín dụng";
    }
}

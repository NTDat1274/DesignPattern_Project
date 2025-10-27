public class CashPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Thanh toán bằng tiền mặt: " + String.format("%.0f", amount) + " VND");
    }

    @Override
    public String getPaymentMethod() {
        return "Tiền mặt";
    }
}

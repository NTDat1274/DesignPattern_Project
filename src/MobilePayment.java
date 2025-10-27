public class MobilePayment implements PaymentStrategy {
    private String phoneNumber;
    private String appName;

    public MobilePayment(String phoneNumber, String appName) {
        this.phoneNumber = phoneNumber;
        this.appName = appName;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Thanh toán qua ứng dụng " + appName + ": " + String.format("%.0f", amount) + " VND");
        System.out.println("Số điện thoại: " + phoneNumber);
    }

    @Override
    public String getPaymentMethod() {
        return "Thanh toán di động (" + appName + ")";
    }
}

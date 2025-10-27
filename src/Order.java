public class Order {
    private Coffee coffee;
    private PaymentStrategy paymentStrategy;

    public Order(Coffee coffee) {
        this.coffee = coffee;
    }

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void displayOrder() {
        System.out.println("=================================");
        System.out.println("ĐƠN HÀNG CỦA BẠN:");
        System.out.println("---------------------------------");
        System.out.println("Món: " + coffee.getDescription());
        System.out.println("Giá: " + String.format("%.0f", coffee.getCost()) + " VND");
        System.out.println("=================================");
    }

    public void processPayment() {
        if (paymentStrategy == null) {
            System.out.println("Vui lòng chọn phương thức thanh toán!");
            return;
        }
        System.out.println("Phương thức thanh toán: " + paymentStrategy.getPaymentMethod());
        paymentStrategy.pay(coffee.getCost());
        System.out.println("Thanh toán thành công! Cảm ơn quý khách!");
        System.out.println("=================================\n");
    }
}

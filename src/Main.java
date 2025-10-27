import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("\n=== HỆ THỐNG ĐẶT HÀNG QUÁN CÀ PHÊ ===");
        System.out.println("Demo: Decorator + Strategy Pattern\n");

        boolean running = true;
        while (running) {
            displayMainMenu();
            int choice = getIntInput("Chọn chức năng: ");

            switch (choice) {
                case 1:
                    orderCoffee();
                    break;
                case 2:
                    System.out.println("\nCảm ơn bạn đã sử dụng hệ thống!");
                    System.out.println("Hẹn gặp lại!\n");
                    running = false;
                    break;
                default:
                    System.out.println("\nLựa chọn không hợp lệ! Vui lòng chọn lại.\n");
            }
        }
        scanner.close();
    }

    private static void displayMainMenu() {
        System.out.println("--- MENU CHÍNH ---");
        System.out.println("1. Đặt cà phê");
        System.out.println("2. Thoát");
        System.out.println("------------------");
    }

    private static void orderCoffee() {
        System.out.println("\n=== ĐẶT HÀNG CÀ PHÊ ===");

        Coffee coffee = new SimpleCoffee();
        System.out.println("\nCà phê cơ bản: " + coffee.getDescription() + " - " +
                          String.format("%.0f", coffee.getCost()) + " VND");

        coffee = selectToppings(coffee);

        displayOrderSummary(coffee);

        PaymentStrategy paymentStrategy = selectPaymentMethod();

        Order order = new Order(coffee);
        order.setPaymentStrategy(paymentStrategy);

        System.out.println("\n=== XỬ LÝ THANH TOÁN ===");
        order.processPayment();

        System.out.println("\nĐơn hàng hoàn tất! Chúc bạn thưởng thức ngon miệng!\n");
        pause();
    }

    private static Coffee selectToppings(Coffee coffee) {
        System.out.println("\n=== CHỌN TOPPING ===");

        boolean addingToppings = true;
        while (addingToppings) {
            System.out.println("\nTopping hiện có:");
            System.out.println("1. Sữa (+5,000 VND)");
            System.out.println("2. Đường (+2,000 VND)");
            System.out.println("3. Kem tươi (+8,000 VND)");
            System.out.println("4. Không thêm gì nữa");

            int choice = getIntInput("\nChọn topping (1-4): ");

            switch (choice) {
                case 1:
                    coffee = new MilkDecorator(coffee);
                    System.out.println("Đã thêm Sữa");
                    break;
                case 2:
                    coffee = new SugarDecorator(coffee);
                    System.out.println("Đã thêm Đường");
                    break;
                case 3:
                    coffee = new WhippedCreamDecorator(coffee);
                    System.out.println("Đã thêm Kem tươi");
                    break;
                case 4:
                    addingToppings = false;
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }

        return coffee;
    }

    private static void displayOrderSummary(Coffee coffee) {
        System.out.println("\n=== ĐƠN HÀNG CỦA BẠN ===");
        System.out.println("Món: " + coffee.getDescription());
        System.out.println("Tổng tiền: " + String.format("%.0f VND", coffee.getCost()));
        System.out.println("========================");
    }

    private static PaymentStrategy selectPaymentMethod() {
        System.out.println("\n=== CHỌN PHƯƠNG THỨC THANH TOÁN ===");
        System.out.println("1. Tiền mặt");
        System.out.println("2. Thẻ tín dụng");
        System.out.println("3. Thanh toán di động");
        System.out.println("===================================");

        int choice = getIntInput("\nChọn phương thức (1-3): ");

        switch (choice) {
            case 1:
                return new CashPayment();
            case 2:
                String cardNumber = getCardNumber();
                System.out.print("Nhập tên chủ thẻ: ");
                String cardHolder = scanner.nextLine();
                return new CreditCardPayment(cardNumber, cardHolder);
            case 3:
                String phone = getPhoneNumber();
                System.out.println("\nChọn ứng dụng:");
                System.out.println("1. MoMo");
                System.out.println("2. ZaloPay");
                System.out.println("3. VNPay");
                int appChoice = getIntInput("Chọn ứng dụng: ");
                String appName = appChoice == 1 ? "MoMo" : (appChoice == 2 ? "ZaloPay" : "VNPay");
                return new MobilePayment(phone, appName);
            default:
                System.out.println("Lựa chọn không hợp lệ! Mặc định dùng tiền mặt.");
                return new CashPayment();
        }
    }

    private static String getPhoneNumber() {
        String phone;
        while (true) {
            System.out.print("Nhập số điện thoại (10 số): ");
            phone = scanner.nextLine().trim();

            if (!phone.matches("\\d+")) {
                System.out.println("Lỗi: Số điện thoại chỉ được chứa chữ số! Vui lòng nhập lại.");
                continue;
            }

            if (phone.length() != 10) {
                System.out.println("Lỗi: Số điện thoại phải có đúng 10 số! (Bạn đã nhập " + phone.length() + " số)");
                continue;
            }

            break;
        }
        return phone;
    }

    private static String getCardNumber() {
        String cardNumber;
        while (true) {
            System.out.print("Nhập số thẻ (16 số): ");
            cardNumber = scanner.nextLine().trim();

            if (!cardNumber.matches("\\d+")) {
                System.out.println("Lỗi: Số thẻ chỉ được chứa chữ số! Vui lòng nhập lại.");
                continue;
            }

            if (cardNumber.length() != 16) {
                System.out.println("Lỗi: Số thẻ phải có đúng 16 số! (Bạn đã nhập " + cardNumber.length() + " số)");
                continue;
            }

            break;
        }
        return cardNumber;
    }

    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Vui lòng nhập số! " + prompt);
            scanner.next();
        }
        int input = scanner.nextInt();
        scanner.nextLine();
        return input;
    }

    private static void pause() {
        System.out.print("\nNhấn Enter để tiếp tục...");
        scanner.nextLine();
        System.out.println();
    }
}


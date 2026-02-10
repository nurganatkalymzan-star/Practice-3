import java.util.ArrayList;
import java.util.List;

//////////////////// ORDER ////////////////////

class OrderItem {
    private String name;
    private int quantity;
    private double price;

    public OrderItem(String name, int quantity, double price) {
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    public double getTotal() {
        return quantity * price;
    }
}

class Order {
    private List<OrderItem> items = new ArrayList<>();
    private Payment paymentMethod;
    private Delivery deliveryMethod;

    public void addItem(OrderItem item) {
        items.add(item);
    }

    public double getTotalPrice() {
        double sum = 0;
        for (OrderItem item : items) {
            sum += item.getTotal();
        }
        return sum;
    }

    public void setPaymentMethod(Payment paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public void setDeliveryMethod(Delivery deliveryMethod) {
        this.deliveryMethod = deliveryMethod;
    }

    public Payment getPaymentMethod() {
        return paymentMethod;
    }

    public Delivery getDeliveryMethod() {
        return deliveryMethod;
    }
}

//////////////////// PAYMENT ////////////////////

interface Payment {
    void processPayment(double amount);
}

class CreditCardPayment implements Payment {
    public void processPayment(double amount) {
        System.out.println("Paid by credit card: " + amount);
    }
}

class PayPalPayment implements Payment {
    public void processPayment(double amount) {
        System.out.println("Paid via PayPal: " + amount);
    }
}

class BankTransferPayment implements Payment {
    public void processPayment(double amount) {
        System.out.println("Paid via bank transfer: " + amount);
    }
}

//////////////////// DELIVERY ////////////////////

interface Delivery {
    void deliver(Order order);
}

class CourierDelivery implements Delivery {
    public void deliver(Order order) {
        System.out.println("Delivered by courier");
    }
}

class PostDelivery implements Delivery {
    public void deliver(Order order) {
        System.out.println("Delivered by post");
    }
}

class PickUpPointDelivery implements Delivery {
    public void deliver(Order order) {
        System.out.println("Picked up from pickup point");
    }
}

//////////////////// NOTIFICATION ////////////////////

interface Notification {
    void send(String message);
}

class EmailNotification implements Notification {
    public void send(String message) {
        System.out.println("Email notification: " + message);
    }
}

class SmsNotification implements Notification {
    public void send(String message) {
        System.out.println("SMS notification: " + message);
    }
}

//////////////////// DISCOUNT ////////////////////

interface DiscountRule {
    double apply(double total);
}

class PercentageDiscount implements DiscountRule {
    private double percent;

    public PercentageDiscount(double percent) {
        this.percent = percent;
    }

    public double apply(double total) {
        return total - (total * percent / 100);
    }
}

class FixedDiscount implements DiscountRule {
    private double amount;

    public FixedDiscount(double amount) {
        this.amount = amount;
    }

    public double apply(double total) {
        return total - amount;
    }
}

class DiscountCalculator {
    private List<DiscountRule> discounts = new ArrayList<>();

    public void addDiscount(DiscountRule discount) {
        discounts.add(discount);
    }

    public double calculate(double total) {
        for (DiscountRule discount : discounts) {
            total = discount.apply(total);
        }
        return total;
    }
}

//////////////////// EXAMPLE ////////////////////

class Main {
    public static void main(String[] args) {

        Order order = new Order();
        order.addItem(new OrderItem("Laptop", 1, 300000));
        order.addItem(new OrderItem("Mouse", 2, 7000));

        order.setPaymentMethod(new CreditCardPayment());
        order.setDeliveryMethod(new CourierDelivery());

        DiscountCalculator discountCalculator = new DiscountCalculator();
        discountCalculator.addDiscount(new PercentageDiscount(10));
        discountCalculator.addDiscount(new FixedDiscount(5000));

        double total = order.getTotalPrice();
        double finalPrice = discountCalculator.calculate(total);

        order.getPaymentMethod().processPayment(finalPrice);
        order.getDeliveryMethod().deliver(order);

        Notification notification = new EmailNotification();
        notification.send("Order completed. Final price: " + finalPrice);
    }
}

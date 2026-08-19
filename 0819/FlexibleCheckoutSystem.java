interface PricingPolicy { double calculateFinalPrice(double originalPrice); }
class RegularPricePolicy implements PricingPolicy { @Override public double calculateFinalPrice(double price) { return Math.max(0, price); } }
class VipDiscountPolicy implements PricingPolicy { @Override public double calculateFinalPrice(double price) { return Math.max(0, price) * .85; } }
class ThresholdDiscountPolicy implements PricingPolicy { @Override public double calculateFinalPrice(double price) { price = Math.max(0, price); return price >= 2000 ? price - 300 : price; } }

interface NotificationChannel { boolean send(String orderId, double finalPrice); }
class CheckoutEmailChannel implements NotificationChannel {
    @Override public boolean send(String orderId, double finalPrice) { System.out.printf("Email：訂單 %s 已成立，應付 %.0f%n", orderId, finalPrice); return true; }
}
class CheckoutSmsChannel implements NotificationChannel {
    @Override public boolean send(String orderId, double finalPrice) { System.out.printf("SMS：訂單 %s 已成立，應付 %.0f%n", orderId, finalPrice); return true; }
}
class CheckoutConsoleChannel implements NotificationChannel {
    @Override public boolean send(String orderId, double finalPrice) { System.out.printf("Console：訂單 %s 已成立，應付 %.0f%n", orderId, finalPrice); return true; }
}
class CheckoutResult {
    private final String orderId; private final double originalPrice, finalPrice; private final boolean notificationSent;
    CheckoutResult(String orderId, double originalPrice, double finalPrice, boolean notificationSent) { this.orderId = orderId; this.originalPrice = originalPrice; this.finalPrice = finalPrice; this.notificationSent = notificationSent; }
    @Override public String toString() { return String.format("CheckoutResult{orderId='%s', original=%.0f, final=%.0f, notified=%s}", orderId, originalPrice, finalPrice, notificationSent); }
}
public class FlexibleCheckoutSystem {
    static CheckoutResult checkout(String orderId, double price, PricingPolicy pricing, NotificationChannel channel) {
        double original = Math.max(0, price), finalPrice = pricing.calculateFinalPrice(original);
        return new CheckoutResult(orderId, original, finalPrice, channel.send(orderId, finalPrice));
    }
    public static void main(String[] args) {
        PricingPolicy[] policies = { new RegularPricePolicy(), new VipDiscountPolicy(), new ThresholdDiscountPolicy() };
        NotificationChannel[] channels = { new CheckoutEmailChannel(), new CheckoutSmsChannel(), new CheckoutConsoleChannel() };
        int orderNumber = 1;
        for (PricingPolicy policy : policies) {
            for (NotificationChannel channel : channels) {
                System.out.println(checkout("ORD-" + orderNumber++, 2400, policy, channel));
            }
        }
    }
}

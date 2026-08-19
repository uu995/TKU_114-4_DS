interface DeliveryMethod { int calculateFee(int orderAmount); String getEstimate(); }
class HomeDelivery implements DeliveryMethod {
    @Override public int calculateFee(int orderAmount) { return orderAmount >= 1000 ? 0 : 120; }
    @Override public String getEstimate() { return "宅配約 2～3 天送達"; }
}
class ConvenienceStorePickup implements DeliveryMethod {
    @Override public int calculateFee(int orderAmount) { return 60; }
    @Override public String getEstimate() { return "超商到貨後通知取件"; }
}
class SelfPickup implements DeliveryMethod {
    @Override public int calculateFee(int orderAmount) { return 0; }
    @Override public String getEstimate() { return "請於營業時間自取"; }
}
class OrderService {
    private final DeliveryMethod deliveryMethod;
    OrderService(DeliveryMethod deliveryMethod) { this.deliveryMethod = deliveryMethod; }
    void placeOrder(int orderAmount) { System.out.printf("訂單金額 %d，運費 %d；%s%n", Math.max(0, orderAmount), deliveryMethod.calculateFee(Math.max(0, orderAmount)), deliveryMethod.getEstimate()); }
}
public class DeliveryStrategySystem {
    public static void main(String[] args) {
        new OrderService(new HomeDelivery()).placeOrder(800);
        new OrderService(new ConvenienceStorePickup()).placeOrder(800);
        new OrderService(new SelfPickup()).placeOrder(800);
    }
}

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ProductComparatorPractice {
    static class StoreProduct implements Comparable<StoreProduct> {
        private final String id, name;
        private final double price;
        private final int stock;

        StoreProduct(String id, String name, double price, int stock) {
            this.id = id; this.name = name; this.price = Math.max(0, price); this.stock = Math.max(0, stock);
        }
        String getId() { return id; }
        String getName() { return name; }
        double getPrice() { return price; }
        int getStock() { return stock; }
        @Override public int compareTo(StoreProduct other) { return id.compareTo(other.id); }
        @Override public String toString() { return id + " " + name + " $" + price + " stock=" + stock; }
    }

    public static void main(String[] args) {
        List<StoreProduct> products = List.of(
                new StoreProduct("P103", "Mouse", 500, 20), new StoreProduct("P101", "Keyboard", 800, 10),
                new StoreProduct("P105", "Cable", 500, 10), new StoreProduct("P102", "Monitor", 5000, 5),
                new StoreProduct("P104", "Stand", 800, 20));
        List<StoreProduct> byId = new ArrayList<>(products);
        byId.sort(null);
        List<StoreProduct> byPrice = new ArrayList<>(products);
        byPrice.sort(Comparator.comparingDouble(StoreProduct::getPrice).thenComparing(StoreProduct::getName));
        List<StoreProduct> byStock = new ArrayList<>(products);
        byStock.sort(Comparator.comparingInt(StoreProduct::getStock).reversed().thenComparing(StoreProduct::getId));
        System.out.println("原始=" + products);
        System.out.println("依 id=" + byId);
        System.out.println("依 price=" + byPrice);
        System.out.println("依 stock=" + byStock);
    }
}

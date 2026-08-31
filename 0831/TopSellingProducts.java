import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class TopSellingProducts {

    public record Product(String id, int sales) {

        public Product {
            if (id == null || id.isBlank()) {
                throw new IllegalArgumentException("id must not be blank");
            }
            id = id.trim();
            sales = Math.max(0, sales);
        }
    }

    public static List<Product> topSelling(List<Product> products, int k) {
        if (products == null || k <= 0) {
            return List.of();
        }

        Map<String, Integer> combinedSales = new HashMap<>();
        for (Product product : products) {
            if (product != null) {
                combinedSales.merge(product.id(), product.sales(), Integer::sum);
            }
        }

        Comparator<Product> worstFirst = Comparator
                .comparingInt(Product::sales)
                .thenComparing(Product::id, Comparator.reverseOrder());
        PriorityQueue<Product> topProducts = new PriorityQueue<>(worstFirst);

        for (Map.Entry<String, Integer> entry : combinedSales.entrySet()) {
            topProducts.offer(new Product(entry.getKey(), entry.getValue()));
            if (topProducts.size() > k) {
                topProducts.poll();
            }
        }

        List<Product> result = new ArrayList<>(topProducts);
        result.sort(Comparator
                .comparingInt(Product::sales)
                .reversed()
                .thenComparing(Product::id));
        return result;
    }

    public static void main(String[] args) {
        List<Product> products = new ArrayList<>();
        products.add(new Product("P03", 80));
        products.add(new Product("P01", 100));
        products.add(new Product("P02", 90));
        products.add(new Product("P01", 30));
        products.add(new Product("P04", 90));
        products.add(new Product("P05", -5));
        products.add(null);

        System.out.println("top 3 = " + topSelling(products, 3));
        System.out.println("top all = " + topSelling(products, 20));
        System.out.println("top 0 = " + topSelling(products, 0));
        System.out.println("null input = " + topSelling(null, 3));
    }
}

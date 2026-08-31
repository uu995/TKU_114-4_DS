import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class LowestKPriceTracker {

    public static List<Integer> lowestK(List<Integer> prices, int k) {
        if (prices == null || k <= 0) {
            return List.of();
        }

        PriorityQueue<Integer> lowestPrices =
                new PriorityQueue<>(Comparator.reverseOrder());

        for (Integer price : prices) {
            if (price == null || price < 0) {
                continue;
            }

            lowestPrices.offer(price);
            if (lowestPrices.size() > k) {
                lowestPrices.poll();
            }
        }

        List<Integer> result = new ArrayList<>(lowestPrices);
        result.sort(Comparator.naturalOrder());
        return result;
    }

    public static void main(String[] args) {
        List<Integer> prices = new ArrayList<>();
        prices.add(500);
        prices.add(null);
        prices.add(120);
        prices.add(-10);
        prices.add(300);
        prices.add(120);
        prices.add(80);

        System.out.println("lowest 3 = " + lowestK(prices, 3));
        System.out.println("k larger than data = " + lowestK(prices, 20));
        System.out.println("k zero = " + lowestK(prices, 0));
        System.out.println("null input = " + lowestK(null, 3));
        System.out.println("empty input = " + lowestK(List.of(), 3));
    }
}

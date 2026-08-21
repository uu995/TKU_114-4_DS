import java.util.ArrayList;
import java.util.List;

public class WildcardNumberTools {
    static double average(List<? extends Number> values) {
        if (values == null || values.isEmpty()) return 0.0;
        double total = 0.0;
        for (Number value : values) total += value.doubleValue();
        return total / values.size();
    }

    static double maximum(List<? extends Number> values) {
        if (values == null || values.isEmpty()) return Double.NaN;
        double maximum = Double.NEGATIVE_INFINITY;
        for (Number value : values) maximum = Math.max(maximum, value.doubleValue());
        return maximum;
    }

    static void addRange(List<? super Integer> target, int start, int end) {
        if (target == null || start > end) return;
        for (int value = start; value <= end; value++) {
            target.add(value);
            if (value == Integer.MAX_VALUE) break;
        }
    }

    public static void main(String[] args) {
        List<Integer> integers = new ArrayList<>(List.of(80, 90));
        List<Double> doubles = List.of(1.5, 3.5);
        addRange(integers, 60, 70);
        addRange(integers, 5, 1);
        System.out.println("integers average=" + average(integers) + ", maximum=" + maximum(integers));
        System.out.println("doubles average=" + average(doubles) + ", maximum=" + maximum(doubles));
        System.out.println("empty maximum=" + maximum(List.<Integer>of()));
    }
}

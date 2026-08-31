import java.util.List;

public class HeapPropertyValidator {

    public static boolean isMinHeap(List<Integer> values) {
        if (values == null) {
            return false;
        }

        for (int parent = 0; parent < values.size(); parent++) {
            Integer parentValue = values.get(parent);
            if (parentValue == null) {
                return false;
            }

            int left = parent * 2 + 1;
            int right = parent * 2 + 2;

            if (left < values.size()) {
                Integer leftValue = values.get(left);
                if (leftValue == null || parentValue > leftValue) {
                    return false;
                }
            }

            if (right < values.size()) {
                Integer rightValue = values.get(right);
                if (rightValue == null || parentValue > rightValue) {
                    return false;
                }
            }
        }

        return true;
    }

    public static boolean isMaxHeap(List<Integer> values) {
        if (values == null) {
            return false;
        }

        for (int parent = 0; parent < values.size(); parent++) {
            Integer parentValue = values.get(parent);
            if (parentValue == null) {
                return false;
            }

            int left = parent * 2 + 1;
            int right = parent * 2 + 2;

            if (left < values.size()) {
                Integer leftValue = values.get(left);
                if (leftValue == null || parentValue < leftValue) {
                    return false;
                }
            }

            if (right < values.size()) {
                Integer rightValue = values.get(right);
                if (rightValue == null || parentValue < rightValue) {
                    return false;
                }
            }
        }

        return true;
    }

    public static void main(String[] args) {
        System.out.println("null min = " + isMinHeap(null));
        System.out.println("empty min = " + isMinHeap(List.of()));
        System.out.println("single max = " + isMaxHeap(List.of(7)));
        System.out.println("valid min = "
                + isMinHeap(List.of(10, 20, 15, 40, 30)));
        System.out.println("invalid min = "
                + isMinHeap(List.of(20, 30, 15)));
        System.out.println("valid max = "
                + isMaxHeap(List.of(50, 40, 50, 25, 30)));
        System.out.println("invalid max = "
                + isMaxHeap(List.of(40, 50, 30)));
    }
}

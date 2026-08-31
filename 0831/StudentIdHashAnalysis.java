import java.util.ArrayList;
import java.util.List;

public class StudentIdHashAnalysis {

    public record Analysis(List<Integer> bucketSizes, int totalCollisions,
            int maximumChain, double averageChainLength) {

        @Override
        public String toString() {
            return "bucket sizes=" + bucketSizes
                    + ", collisions=" + totalCollisions
                    + ", maximum chain=" + maximumChain
                    + ", average chain="
                    + String.format("%.2f", averageChainLength);
        }
    }

    public static Analysis analyze(List<String> studentIds, int bucketCount) {
        if (bucketCount <= 0) {
            throw new IllegalArgumentException("bucketCount must be positive");
        }

        int[] bucketSizes = new int[bucketCount];
        int validCount = 0;

        if (studentIds != null) {
            for (String studentId : studentIds) {
                if (studentId == null || studentId.isBlank()) {
                    continue;
                }

                int index = Math.floorMod(
                        studentId.trim().hashCode(), bucketCount);
                bucketSizes[index]++;
                validCount++;
            }
        }

        int collisions = 0;
        int maximumChain = 0;
        List<Integer> sizes = new ArrayList<>();

        for (int size : bucketSizes) {
            sizes.add(size);
            collisions += Math.max(0, size - 1);
            maximumChain = Math.max(maximumChain, size);
        }

        double average = (double) validCount / bucketCount;
        return new Analysis(List.copyOf(sizes), collisions,
                maximumChain, average);
    }

    public static void compare(List<String> studentIds,
            int firstBucketCount, int secondBucketCount) {
        Analysis first = analyze(studentIds, firstBucketCount);
        Analysis second = analyze(studentIds, secondBucketCount);

        System.out.println(firstBucketCount + " buckets -> " + first);
        System.out.println(secondBucketCount + " buckets -> " + second);

        if (first.totalCollisions() < second.totalCollisions()) {
            System.out.println(firstBucketCount
                    + " buckets has fewer collisions");
        } else if (second.totalCollisions() < first.totalCollisions()) {
            System.out.println(secondBucketCount
                    + " buckets has fewer collisions");
        } else {
            System.out.println("both have the same collision count");
        }
    }

    public static void main(String[] args) {
        List<String> studentIds = new ArrayList<>();
        studentIds.add("411630001");
        studentIds.add("411630002");
        studentIds.add("411630003");
        studentIds.add("411630004");
        studentIds.add("411630005");
        studentIds.add("411630006");
        studentIds.add("411630007");
        studentIds.add("411630008");
        studentIds.add("411630009");
        studentIds.add("411630010");
        studentIds.add(null);
        studentIds.add("  ");

        compare(studentIds, 5, 11);
        System.out.println("empty input -> " + analyze(List.of(), 5));
        System.out.println("null input -> " + analyze(null, 5));
    }
}

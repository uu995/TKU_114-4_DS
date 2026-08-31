import java.util.ArrayList;
import java.util.List;

public class CollisionBucketReport {

    private final List<List<Integer>> buckets;
    private int collisionCount;

    public CollisionBucketReport(int bucketCount) {
        if (bucketCount <= 0) {
            throw new IllegalArgumentException("bucketCount must be positive");
        }

        buckets = new ArrayList<>();
        for (int index = 0; index < bucketCount; index++) {
            buckets.add(new ArrayList<>());
        }
    }

    public boolean add(int key) {
        List<Integer> bucket = buckets.get(bucketIndex(key));

        if (bucket.contains(key)) {
            return false;
        }
        if (!bucket.isEmpty()) {
            collisionCount++;
        }

        bucket.add(key);
        return true;
    }

    public int collisionCount() {
        return collisionCount;
    }

    public int longestChain() {
        int longest = 0;
        for (List<Integer> bucket : buckets) {
            longest = Math.max(longest, bucket.size());
        }
        return longest;
    }

    public List<List<Integer>> bucketSnapshot() {
        List<List<Integer>> result = new ArrayList<>();
        for (List<Integer> bucket : buckets) {
            result.add(List.copyOf(bucket));
        }
        return List.copyOf(result);
    }

    public void printReport() {
        for (int index = 0; index < buckets.size(); index++) {
            System.out.println("bucket " + index + " = " + buckets.get(index));
        }
        System.out.println("collisions = " + collisionCount());
        System.out.println("longest chain = " + longestChain());
    }

    private int bucketIndex(int key) {
        return Math.floorMod(Integer.hashCode(key), buckets.size());
    }

    public static void main(String[] args) {
        CollisionBucketReport report = new CollisionBucketReport(5);

        for (int key : new int[] { 12, 7, 22, -3, 12, 5, 10 }) {
            System.out.println("add " + key + " = " + report.add(key));
        }
        report.printReport();

        System.out.println("\nEmpty input:");
        CollisionBucketReport empty = new CollisionBucketReport(3);
        empty.printReport();
    }
}

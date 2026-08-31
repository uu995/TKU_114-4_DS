import java.util.ArrayList;
import java.util.List;

public class ResizableStringMap {

    private static class Entry {
        String key;
        String value;

        Entry(String key, String value) {
            this.key = key;
            this.value = value;
        }

        @Override
        public String toString() {
            return key + "=" + value;
        }
    }

    private List<List<Entry>> buckets;
    private int size;

    public ResizableStringMap() {
        this(3);
    }

    public ResizableStringMap(int initialBucketCount) {
        if (initialBucketCount <= 0) {
            throw new IllegalArgumentException(
                    "initial bucket count must be positive");
        }
        buckets = createBuckets(initialBucketCount);
    }

    public void put(String key, String value) {
        String normalizedKey = requireKey(key);
        List<Entry> chain = buckets.get(index(normalizedKey));

        for (Entry entry : chain) {
            if (entry.key.equals(normalizedKey)) {
                entry.value = value;
                return;
            }
        }

        chain.add(new Entry(normalizedKey, value));
        size++;

        if (loadFactor() > 0.75) {
            rehash(buckets.size() * 2 + 1);
        }
    }

    public String get(String key) {
        Entry entry = findEntry(requireKey(key));
        return entry == null ? null : entry.value;
    }

    public boolean containsKey(String key) {
        return findEntry(requireKey(key)) != null;
    }

    public boolean remove(String key) {
        String normalizedKey = requireKey(key);
        List<Entry> chain = buckets.get(index(normalizedKey));

        for (int position = 0; position < chain.size(); position++) {
            if (chain.get(position).key.equals(normalizedKey)) {
                chain.remove(position);
                size--;
                return true;
            }
        }
        return false;
    }

    public int size() {
        return size;
    }

    public int bucketCount() {
        return buckets.size();
    }

    public double loadFactor() {
        return (double) size / buckets.size();
    }

    public String bucketReport() {
        StringBuilder report = new StringBuilder();

        for (int index = 0; index < buckets.size(); index++) {
            if (index > 0) {
                report.append(System.lineSeparator());
            }
            report.append(index).append(" -> ").append(buckets.get(index));
        }
        return report.toString();
    }

    private Entry findEntry(String key) {
        for (Entry entry : buckets.get(index(key))) {
            if (entry.key.equals(key)) {
                return entry;
            }
        }
        return null;
    }

    private int index(String key) {
        return Math.floorMod(key.hashCode(), buckets.size());
    }

    private void rehash(int newBucketCount) {
        List<List<Entry>> oldBuckets = buckets;
        buckets = createBuckets(newBucketCount);

        for (List<Entry> chain : oldBuckets) {
            for (Entry entry : chain) {
                buckets.get(index(entry.key)).add(entry);
            }
        }
    }

    private static List<List<Entry>> createBuckets(int bucketCount) {
        List<List<Entry>> result = new ArrayList<>();
        for (int index = 0; index < bucketCount; index++) {
            result.add(new ArrayList<>());
        }
        return result;
    }

    private static String requireKey(String key) {
        if (key == null || key.isBlank()) {
            throw new IllegalArgumentException("key must not be blank");
        }
        return key.trim();
    }

    public static void main(String[] args) {
        ResizableStringMap map = new ResizableStringMap(3);

        map.put("Aa", "first collision value");
        map.put("BB", "second collision value");
        map.put("C", "third value");

        System.out.println("bucket count after rehash = " + map.bucketCount());
        System.out.println("Aa = " + map.get("Aa"));
        System.out.println("BB = " + map.get("BB"));

        map.put("Aa", "updated");
        System.out.println("size after update = " + map.size());
        System.out.println("Aa after update = " + map.get("Aa"));
        System.out.println("remove BB = " + map.remove("BB"));
        System.out.println("remove missing = " + map.remove("missing"));
        System.out.printf("load factor = %.2f%n", map.loadFactor());
        System.out.println(map.bucketReport());
    }
}

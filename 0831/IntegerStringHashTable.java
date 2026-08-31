import java.util.ArrayList;
import java.util.List;

public class IntegerStringHashTable {

    private static class Entry {
        int key;
        String value;

        Entry(int key, String value) {
            this.key = key;
            this.value = value;
        }

        @Override
        public String toString() {
            return key + "=" + value;
        }
    }

    private final List<List<Entry>> buckets;
    private int size;

    public IntegerStringHashTable(int bucketCount) {
        if (bucketCount <= 0) {
            throw new IllegalArgumentException("bucketCount must be positive");
        }

        buckets = new ArrayList<>();
        for (int index = 0; index < bucketCount; index++) {
            buckets.add(new ArrayList<>());
        }
    }

    public void put(int key, String value) {
        List<Entry> bucket = buckets.get(bucketIndex(key));

        for (Entry entry : bucket) {
            if (entry.key == key) {
                entry.value = value;
                return;
            }
        }

        bucket.add(new Entry(key, value));
        size++;
    }

    public String get(int key) {
        Entry entry = findEntry(key);
        return entry == null ? null : entry.value;
    }

    public boolean containsKey(int key) {
        return findEntry(key) != null;
    }

    public boolean remove(int key) {
        List<Entry> bucket = buckets.get(bucketIndex(key));

        for (int index = 0; index < bucket.size(); index++) {
            if (bucket.get(index).key == key) {
                bucket.remove(index);
                size--;
                return true;
            }
        }

        return false;
    }

    public int size() {
        return size;
    }

    public String bucketReport() {
        StringBuilder report = new StringBuilder();

        for (int index = 0; index < buckets.size(); index++) {
            if (index > 0) {
                report.append(System.lineSeparator());
            }
            report.append(index)
                    .append(" -> ")
                    .append(buckets.get(index));
        }

        return report.toString();
    }

    private Entry findEntry(int key) {
        for (Entry entry : buckets.get(bucketIndex(key))) {
            if (entry.key == key) {
                return entry;
            }
        }
        return null;
    }

    private int bucketIndex(int key) {
        return Math.floorMod(Integer.hashCode(key), buckets.size());
    }

    public static void main(String[] args) {
        IntegerStringHashTable table = new IntegerStringHashTable(5);

        table.put(12, "A");
        table.put(7, "B");
        table.put(22, "C");
        table.put(-3, "D");

        System.out.println("size after collision keys = " + table.size());
        table.put(7, "B2");
        System.out.println("size after update = " + table.size());
        System.out.println("get 7 = " + table.get(7));
        System.out.println("contains -3 = " + table.containsKey(-3));
        System.out.println("contains missing = " + table.containsKey(99));
        System.out.println("remove 12 = " + table.remove(12));
        System.out.println("remove missing = " + table.remove(12));
        System.out.println("size = " + table.size());
        System.out.println("bucket report:\n" + table.bucketReport());

        IntegerStringHashTable empty = new IntegerStringHashTable(3);
        System.out.println("empty report:\n" + empty.bucketReport());
    }
}

import java.util.ArrayList;
import java.util.List;

public class Q04_ChainedHashTable {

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

    public Q04_ChainedHashTable(int bucketCount) {
        if (bucketCount <= 0) {
            throw new IllegalArgumentException("bucketCount must be positive");
        }

        buckets = new ArrayList<>();
        for (int index = 0; index < bucketCount; index++) {
            buckets.add(new ArrayList<>());
        }
    }

    public void put(int key, String value) {
        List<Entry> chain = buckets.get(index(key));

        for (Entry entry : chain) {
            if (entry.key == key) {
                entry.value = value;
                return;
            }
        }

        chain.add(new Entry(key, value));
        size++;
    }

    public String get(int key) {
        for (Entry entry : buckets.get(index(key))) {
            if (entry.key == key) {
                return entry.value;
            }
        }
        return null;
    }

    public boolean remove(int key) {
        List<Entry> chain = buckets.get(index(key));

        for (int position = 0; position < chain.size(); position++) {
            if (chain.get(position).key == key) {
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

    public int longestChain() {
        int longest = 0;
        for (List<Entry> chain : buckets) {
            longest = Math.max(longest, chain.size());
        }
        return longest;
    }

    private int index(int key) {
        return Math.floorMod(Integer.hashCode(key), buckets.size());
    }

    public static void main(String[] args) {
        Q04_ChainedHashTable table = new Q04_ChainedHashTable(5);

        table.put(12, "A");
        table.put(7, "B");
        table.put(22, "C");
        table.put(-3, "D");

        System.out.println("size after collisions = " + table.size());
        System.out.println("longest chain = " + table.longestChain());
        table.put(7, "B2");
        System.out.println("updated value = " + table.get(7));
        System.out.println("size after update = " + table.size());
        System.out.println("remove 12 = " + table.remove(12));
        System.out.println("remove missing = " + table.remove(99));
        System.out.println("missing get = " + table.get(99));
    }
}

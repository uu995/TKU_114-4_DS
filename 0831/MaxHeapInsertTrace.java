import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class MaxHeapInsertTrace {

    private final List<Integer> data = new ArrayList<>();

    public void add(int value) {
        data.add(value);
        int index = data.size() - 1;

        while (index > 0) {
            int parent = (index - 1) / 2;
            if (data.get(parent) >= data.get(index)) {
                break;
            }

            swap(parent, index);
            index = parent;
        }

        System.out.println("add " + value + " -> " + data);
    }

    public int peekMax() {
        if (data.isEmpty()) {
            throw new NoSuchElementException("heap is empty");
        }
        return data.get(0);
    }

    public List<Integer> snapshot() {
        return List.copyOf(data);
    }

    private void swap(int first, int second) {
        int temp = data.get(first);
        data.set(first, data.get(second));
        data.set(second, temp);
    }

    public static void main(String[] args) {
        MaxHeapInsertTrace heap = new MaxHeapInsertTrace();

        for (int value : new int[] { 25, 40, 10, 50, 30, 50 }) {
            heap.add(value);
        }

        System.out.println("snapshot = " + heap.snapshot());
        System.out.println("root = " + heap.peekMax());
    }
}

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class IntegerMinHeap {

    private final List<Integer> data = new ArrayList<>();

    public void add(int value) {
        data.add(value);
        bubbleUp(data.size() - 1);
    }

    public int peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("heap is empty");
        }
        return data.get(0);
    }

    public int removeMin() {
        if (isEmpty()) {
            throw new NoSuchElementException("heap is empty");
        }

        int result = data.get(0);
        int last = data.remove(data.size() - 1);

        if (!data.isEmpty()) {
            data.set(0, last);
            bubbleDown(0);
        }

        return result;
    }

    public int size() {
        return data.size();
    }

    public boolean isEmpty() {
        return data.isEmpty();
    }

    public List<Integer> snapshot() {
        return List.copyOf(data);
    }

    private void bubbleUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;
            if (data.get(parent) <= data.get(index)) {
                return;
            }

            swap(parent, index);
            index = parent;
        }
    }

    private void bubbleDown(int index) {
        while (true) {
            int left = index * 2 + 1;
            int right = index * 2 + 2;

            if (left >= data.size()) {
                return;
            }

            int smallerChild = left;
            if (right < data.size()
                    && data.get(right) < data.get(left)) {
                smallerChild = right;
            }

            if (data.get(index) <= data.get(smallerChild)) {
                return;
            }

            swap(index, smallerChild);
            index = smallerChild;
        }
    }

    private void swap(int first, int second) {
        int temp = data.get(first);
        data.set(first, data.get(second));
        data.set(second, temp);
    }

    private static void verifyEmptyOperations(IntegerMinHeap heap) {
        try {
            heap.peek();
            System.out.println("peek on empty: no exception");
        } catch (NoSuchElementException exception) {
            System.out.println("peek on empty: " + exception.getMessage());
        }

        try {
            heap.removeMin();
            System.out.println("removeMin on empty: no exception");
        } catch (NoSuchElementException exception) {
            System.out.println("removeMin on empty: " + exception.getMessage());
        }
    }

    public static void main(String[] args) {
        IntegerMinHeap heap = new IntegerMinHeap();

        verifyEmptyOperations(heap);

        for (int value : new int[] { 30, 10, 20, 50, 40, 15, 10 }) {
            heap.add(value);
        }

        System.out.println("size = " + heap.size());
        System.out.println("peek = " + heap.peek());

        List<Integer> removed = new ArrayList<>();
        while (!heap.isEmpty()) {
            removed.add(heap.removeMin());
        }

        System.out.println("remove order = " + removed);
        System.out.println("nondecreasing = "
                + removed.equals(removed.stream().sorted().toList()));
    }
}

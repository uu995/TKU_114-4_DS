import java.util.ArrayList;
import java.util.List;

public class Q03_MinHeapRemove {

    private final List<Integer> data = new ArrayList<>();

    public Q03_MinHeapRemove(List<Integer> values) {
        if (values != null) {
            for (Integer value : values) {
                if (value != null) {
                    data.add(value);
                }
            }
        }

        for (int index = data.size() / 2 - 1; index >= 0; index--) {
            bubbleDown(index);
        }
    }

    public Integer removeMin() {
        if (data.isEmpty()) {
            return null;
        }

        int minimum = data.get(0);
        int last = data.remove(data.size() - 1);

        if (!data.isEmpty()) {
            data.set(0, last);
            bubbleDown(0);
        }
        return minimum;
    }

    public Integer peek() {
        return data.isEmpty() ? null : data.get(0);
    }

    public int size() {
        return data.size();
    }

    public List<Integer> snapshot() {
        return List.copyOf(data);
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

    public static void main(String[] args) {
        List<Integer> values = new ArrayList<>();
        values.add(45);
        values.add(null);
        values.add(12);
        values.add(30);
        values.add(8);
        values.add(20);
        values.add(18);

        Q03_MinHeapRemove heap = new Q03_MinHeapRemove(values);
        System.out.println("heap = " + heap.snapshot());

        List<Integer> removalOrder = new ArrayList<>();
        while (heap.size() > 0) {
            removalOrder.add(heap.removeMin());
        }
        System.out.println("removal order = " + removalOrder);
        System.out.println("empty peek = " + heap.peek());
        System.out.println("empty remove = " + heap.removeMin());

        Q03_MinHeapRemove single = new Q03_MinHeapRemove(List.of(7));
        System.out.println("single remove = " + single.removeMin());
        System.out.println("single now empty = " + single.snapshot());
    }
}

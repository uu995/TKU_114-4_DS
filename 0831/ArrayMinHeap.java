import java.util.Arrays;
import java.util.NoSuchElementException;

public class ArrayMinHeap {

    private int[] data;
    private int size;

    public ArrayMinHeap() {
        this(4);
    }

    public ArrayMinHeap(int initialCapacity) {
        if (initialCapacity <= 0) {
            throw new IllegalArgumentException(
                    "initial capacity must be positive");
        }
        data = new int[initialCapacity];
    }

    public void add(int value) {
        ensureCapacity();
        data[size] = value;
        bubbleUp(size);
        size++;
    }

    public int peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("heap is empty");
        }
        return data[0];
    }

    public int remove() {
        if (isEmpty()) {
            throw new NoSuchElementException("heap is empty");
        }

        int result = data[0];
        size--;

        if (size > 0) {
            data[0] = data[size];
            bubbleDown(0);
        }

        return result;
    }

    public int removeMin() {
        return remove();
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int[] snapshot() {
        return Arrays.copyOf(data, size);
    }

    public int capacity() {
        return data.length;
    }

    private void ensureCapacity() {
        if (size == data.length) {
            data = Arrays.copyOf(data, data.length * 2);
        }
    }

    private void bubbleUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;
            if (data[parent] <= data[index]) {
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

            if (left >= size) {
                return;
            }

            int smallerChild = left;
            if (right < size && data[right] < data[left]) {
                smallerChild = right;
            }

            if (data[index] <= data[smallerChild]) {
                return;
            }

            swap(index, smallerChild);
            index = smallerChild;
        }
    }

    private void swap(int first, int second) {
        int temp = data[first];
        data[first] = data[second];
        data[second] = temp;
    }

    public static void main(String[] args) {
        ArrayMinHeap heap = new ArrayMinHeap(2);
        int[] values = {
            45, 12, 30, 8, 20, 18, 55, 3, 27, 41,
            15, 9, 60, 1, 35, 22, 7, 50, 6, 13
        };

        for (int value : values) {
            heap.add(value);
        }

        System.out.println("size = " + heap.size());
        System.out.println("capacity = " + heap.capacity());
        System.out.println("snapshot = " + Arrays.toString(heap.snapshot()));
        System.out.println("peek = " + heap.peek());

        int previous = Integer.MIN_VALUE;
        boolean nondecreasing = true;
        while (!heap.isEmpty()) {
            int current = heap.remove();
            if (current < previous) {
                nondecreasing = false;
            }
            previous = current;
        }
        System.out.println("nondecreasing removal = " + nondecreasing);

        try {
            heap.remove();
        } catch (NoSuchElementException exception) {
            System.out.println("empty remove = " + exception.getMessage());
        }
    }
}

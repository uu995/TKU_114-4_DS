public class GenericArrayStackDemo {
    static class ArrayStack<T> {
        private final Object[] data; private int size;
        ArrayStack(int capacity) { data = new Object[Math.max(1, capacity)]; }
        boolean push(T value) { if (value == null || isFull()) return false; data[size++] = value; return true; }
        @SuppressWarnings("unchecked") T pop() { if (isEmpty()) return null; T value=(T)data[--size]; data[size]=null; return value; }
        @SuppressWarnings("unchecked") T peek() { return isEmpty() ? null : (T)data[size-1]; }
        int size() { return size; } boolean isEmpty() { return size==0; } boolean isFull() { return size==data.length; }
    }
    public static void main(String[] args) {
        ArrayStack<String> words=new ArrayStack<>(2); words.push("A"); words.push("B");
        System.out.println("overflow=" + words.push("C") + ", peek=" + words.peek() + ", pop=" + words.pop());
        ArrayStack<Integer> numbers=new ArrayStack<>(2); numbers.push(10); numbers.push(20);
        System.out.println("integer pop=" + numbers.pop() + ", size=" + numbers.size() + ", empty=" + new ArrayStack<Integer>(1).pop());
    }
}

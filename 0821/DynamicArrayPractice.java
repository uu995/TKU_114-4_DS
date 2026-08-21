import java.util.Arrays;

public class DynamicArrayPractice {
    static class DynamicArray<T> {
        private Object[] data; private int size;
        DynamicArray(int capacity) { data=new Object[Math.max(1,capacity)]; }
        void add(T value) { add(size,value); }
        void add(int index,T value) { if(index<0||index>size) throw new IndexOutOfBoundsException(); ensure(); System.arraycopy(data,index,data,index+1,size-index); data[index]=value; size++; }
        @SuppressWarnings("unchecked") T get(int index) { check(index); return (T)data[index]; }
        @SuppressWarnings("unchecked") T set(int index,T value) { check(index); T old=(T)data[index]; data[index]=value; return old; }
        @SuppressWarnings("unchecked") T remove(int index) { check(index); T old=(T)data[index]; System.arraycopy(data,index+1,data,index,size-index-1); data[--size]=null; return old; }
        int size(){return size;} int capacity(){return data.length;}
        private void ensure(){if(size==data.length)data=Arrays.copyOf(data,data.length*2);}
        private void check(int index){if(index<0||index>=size)throw new IndexOutOfBoundsException("index="+index);}
        public String toString(){return Arrays.toString(Arrays.copyOf(data,size));}
    }
    public static void main(String[] args) {
        DynamicArray<String> words=new DynamicArray<>(2); words.add("A");words.add("C");words.add(1,"B");System.out.println(words+" remove="+words.remove(0)+" cap="+words.capacity());
        DynamicArray<Integer> nums=new DynamicArray<>(1);nums.add(1);nums.add(2);System.out.println(nums+" set old="+nums.set(1,20));
        try { nums.get(-1); } catch(IndexOutOfBoundsException e){System.out.println("invalid index handled");}
        try { new DynamicArray<String>(1).remove(0); } catch(IndexOutOfBoundsException e){System.out.println("empty remove handled");}
    }
}

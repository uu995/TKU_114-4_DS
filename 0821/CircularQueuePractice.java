import java.util.Arrays;

public class CircularQueuePractice {
    static class CircularQueue<T> {
        private final Object[] data; private int front,rear,size;
        CircularQueue(int capacity){data=new Object[Math.max(1,capacity)];}
        boolean enqueue(T value){if(value==null||size==data.length)return false;data[rear]=value;rear=(rear+1)%data.length;size++;return true;}
        @SuppressWarnings("unchecked") T dequeue(){if(size==0)return null;T value=(T)data[front];data[front]=null;front=(front+1)%data.length;size--;return value;}
        void state(String action){System.out.println(action+" "+Arrays.toString(data)+" front="+front+" rear="+rear+" size="+size);}
    }
    public static void main(String[] args) {
        CircularQueue<String> q=new CircularQueue<>(4);
        for(String s:new String[]{"A","B","C"}){q.enqueue(s);q.state("enqueue "+s);} 
        q.dequeue();q.state("dequeue");q.dequeue();q.state("dequeue");
        for(String s:new String[]{"D","E","F"}){q.enqueue(s);q.state("enqueue "+s);} q.dequeue();q.state("dequeue");q.enqueue("G");q.state("enqueue G");
        String value; while((value=q.dequeue())!=null){System.out.println("FIFO="+value);q.state("dequeue");}
    }
}

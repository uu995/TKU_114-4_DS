import java.util.*;
 public class Q05_BoundedBox<T extends Comparable<T>>  {
     private final int cap;
     private final List<T> a=new ArrayList<>();
     public Q05_BoundedBox(int c) {
        if(c<1)throw new IllegalArgumentException();
        cap=c;
        
    }
     public boolean add(T v) {
        if(v==null||isFull())return false;
        a.add(v);
        return true;
        
    }
     public int size() {
        return a.size();
        
    }
     public boolean isFull() {
        return a.size()==cap;
        
    }
     public T minimum() {
        return a.isEmpty()?null:Collections.min(a);
        
    }
     public T maximum() {
        return a.isEmpty()?null:Collections.max(a);
        
    }
     public int countGreaterThan(T t) {
        int n=0;
        if(t!=null)for(T v:a)if(v.compareTo(t)>0)n++;
        return n;
        
    }
     public List<T> snapshot() {
        return new ArrayList<>(a);
        
    }
     
}


import java.util.ArrayDeque;
import java.util.Deque;

public class CounterWaitingQueue {
    static class Customer { final String id, name; Customer(String id, String name) { this.id=id; this.name=name; } public String toString(){return id+" "+name;} }
    static class Counter { final Deque<Customer> waiting = new ArrayDeque<>();
        void join(Customer customer) { if (customer != null) waiting.offerLast(customer); }
        Customer next() { return waiting.peekFirst(); }
        Customer serve() { return waiting.pollFirst(); }
        int size() { return waiting.size(); }
    }
    public static void main(String[] args) {
        Counter counter = new Counter(); counter.join(new Customer("C01", "Amy")); counter.join(new Customer("C02", "Ben"));
        System.out.println("next=" + counter.next()); System.out.println("serve=" + counter.serve());
        System.out.println("waiting=" + counter.size()); System.out.println("serve=" + counter.serve()); System.out.println("empty=" + counter.serve());
    }
}

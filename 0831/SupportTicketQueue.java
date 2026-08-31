import java.util.Comparator;
import java.util.PriorityQueue;

public class SupportTicketQueue {

    public record Ticket(String id, int severity, long createdOrder) {

        public Ticket {
            if (id == null || id.isBlank()) {
                throw new IllegalArgumentException("id must not be blank");
            }
            id = id.trim();
        }
    }

    private final PriorityQueue<Ticket> tickets;

    public SupportTicketQueue() {
        Comparator<Ticket> order = Comparator
                .comparingInt(Ticket::severity)
                .reversed()
                .thenComparingLong(Ticket::createdOrder)
                .thenComparing(Ticket::id);
        tickets = new PriorityQueue<>(order);
    }

    public void offer(Ticket ticket) {
        if (ticket == null) {
            throw new IllegalArgumentException("ticket must not be null");
        }
        tickets.offer(ticket);
    }

    public Ticket poll() {
        return tickets.poll();
    }

    public int size() {
        return tickets.size();
    }

    public static void main(String[] args) {
        SupportTicketQueue queue = new SupportTicketQueue();

        queue.offer(new Ticket("normal-1", 2, 1));
        queue.offer(new Ticket("urgent-2", 5, 4));
        queue.offer(new Ticket("urgent-1", 5, 2));
        queue.offer(new Ticket("medium-1", 3, 3));
        queue.offer(new Ticket("urgent-1b", 5, 2));

        while (queue.size() > 0) {
            Ticket ticket = queue.poll();
            System.out.println(ticket.id() + "|" + ticket.severity()
                    + "|" + ticket.createdOrder());
        }

        System.out.println("empty poll = " + queue.poll());
    }
}

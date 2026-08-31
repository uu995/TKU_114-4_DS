import java.util.Comparator;
import java.util.PriorityQueue;

public class EventSimulationQueue {

    public record Event(long time, String type, long sequence) {

        public Event {
            if (type == null || type.isBlank()) {
                throw new IllegalArgumentException("type must not be blank");
            }
            type = type.trim();
        }
    }

    private final PriorityQueue<Event> events;

    public EventSimulationQueue() {
        Comparator<Event> order = Comparator
                .comparingLong(Event::time)
                .thenComparingLong(Event::sequence)
                .thenComparing(Event::type);
        events = new PriorityQueue<>(order);
    }

    public boolean schedule(Event event) {
        if (event == null || containsSequence(event.sequence())) {
            return false;
        }
        return events.offer(event);
    }

    public boolean cancel(long sequence) {
        return events.removeIf(event -> event.sequence() == sequence);
    }

    public Event runNext() {
        return events.poll();
    }

    public int size() {
        return events.size();
    }

    private boolean containsSequence(long sequence) {
        for (Event event : events) {
            if (event.sequence() == sequence) {
                return true;
            }
        }
        return false;
    }

    private static String format(Event event) {
        if (event == null) {
            return "none";
        }
        return event.time() + "|" + event.type() + "|" + event.sequence();
    }

    public static void main(String[] args) {
        EventSimulationQueue simulator = new EventSimulationQueue();

        simulator.schedule(new Event(100, "START", 1));
        simulator.schedule(new Event(250, "BACKUP", 4));
        simulator.schedule(new Event(100, "CHECK", 2));
        simulator.schedule(new Event(180, "UPDATE", 3));

        System.out.println("duplicate sequence = "
                + simulator.schedule(new Event(300, "DUPLICATE", 3)));
        System.out.println("cancel sequence 3 = " + simulator.cancel(3));
        System.out.println("cancel missing = " + simulator.cancel(999));

        while (simulator.size() > 0) {
            System.out.println("execute = " + format(simulator.runNext()));
        }

        System.out.println("empty execute = " + format(simulator.runNext()));
    }
}

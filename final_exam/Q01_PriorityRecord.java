import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class Q01_PriorityRecord {

    public record Job(String id, int priority, long sequence) {
    }

    public static List<String> processOrder(List<Job> jobs) {
        List<String> result = new ArrayList<>();

        if (jobs == null || jobs.isEmpty()) {
            return result;
        }

        Comparator<Job> order = Comparator
                .comparingInt(Job::priority)
                .thenComparingLong(Job::sequence)
                .thenComparing(Job::id,
                        Comparator.nullsLast(String::compareTo));
        PriorityQueue<Job> queue = new PriorityQueue<>(order);

        for (Job job : jobs) {
            if (job != null) {
                queue.offer(job);
            }
        }

        while (!queue.isEmpty()) {
            result.add(String.valueOf(queue.poll().id()));
        }
        return result;
    }

    public static void main(String[] args) {
        List<Job> jobs = new ArrayList<>();
        jobs.add(new Job("C", 2, 1));
        jobs.add(new Job("B", 1, 3));
        jobs.add(null);
        jobs.add(new Job("A", 1, 3));
        jobs.add(new Job("D", 1, 2));

        System.out.println("order = " + processOrder(jobs));
        System.out.println("input size = " + jobs.size());
        System.out.println("empty = " + processOrder(List.of()));
        System.out.println("null = " + processOrder(null));
    }
}

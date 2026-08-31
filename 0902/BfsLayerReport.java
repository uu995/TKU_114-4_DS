import java.util.ArrayDeque;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;

public class BfsLayerReport {

    public static Map<String, Integer> distances(
            Map<String, List<String>> graph, String start) {
        Map<String, Integer> result = new LinkedHashMap<>();

        if (graph == null || start == null || !graph.containsKey(start)) {
            return result;
        }

        Queue<String> queue = new ArrayDeque<>();
        queue.offer(start);
        result.put(start, 0);

        while (!queue.isEmpty()) {
            String current = queue.poll();
            int nextDistance = result.get(current) + 1;

            for (String neighbor : graph.getOrDefault(current, List.of())) {
                if (graph.containsKey(neighbor)
                        && !result.containsKey(neighbor)) {
                    result.put(neighbor, nextDistance);
                    queue.offer(neighbor);
                }
            }
        }

        return result;
    }

    public static void printReport(
            Map<String, List<String>> graph, String start) {
        Map<String, Integer> report = distances(graph, start);

        if (report.isEmpty()) {
            System.out.println("no traversal result");
            return;
        }

        for (Map.Entry<String, Integer> entry : report.entrySet()) {
            System.out.println(entry.getKey() + " distance=" + entry.getValue());
        }
    }

    public static void main(String[] args) {
        Map<String, List<String>> graph = new LinkedHashMap<>();
        graph.put("A", List.of("B", "C"));
        graph.put("B", List.of("A", "D"));
        graph.put("C", List.of("A", "D", "E"));
        graph.put("D", List.of("B", "C", "F"));
        graph.put("E", List.of("C"));
        graph.put("F", List.of("D"));
        graph.put("X", List.of());

        System.out.println("From A:");
        printReport(graph, "A");
        System.out.println("\nFrom isolated X:");
        printReport(graph, "X");
        System.out.println("\nFrom missing vertex:");
        printReport(graph, "MISSING");
        System.out.println("\nEmpty graph:");
        printReport(Map.of(), "A");
    }
}

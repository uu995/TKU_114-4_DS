import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class Q10_UnweightedShortestPath {

    public static List<String> shortestPath(
            Map<String, List<String>> graph,
            String start,
            String target) {
        if (graph == null || start == null || target == null
                || !graph.containsKey(start)
                || !graph.containsKey(target)) {
            return List.of();
        }

        Queue<String> queue = new ArrayDeque<>();
        Set<String> visited = new LinkedHashSet<>();
        Map<String, String> predecessor = new HashMap<>();
        queue.offer(start);
        visited.add(start);

        while (!queue.isEmpty()) {
            String current = queue.poll();
            if (current.equals(target)) {
                break;
            }

            List<String> neighbors = graph.get(current);
            if (neighbors == null) {
                neighbors = List.of();
            }

            for (String neighbor : neighbors) {
                if (neighbor != null
                        && graph.containsKey(neighbor)
                        && visited.add(neighbor)) {
                    predecessor.put(neighbor, current);
                    queue.offer(neighbor);
                }
            }
        }

        if (!visited.contains(target)) {
            return List.of();
        }

        List<String> path = new ArrayList<>();
        for (String current = target;
                current != null;
                current = predecessor.get(current)) {
            path.add(current);
        }
        Collections.reverse(path);
        return List.copyOf(path);
    }

    public static void main(String[] args) {
        Map<String, List<String>> graph = Map.of(
                "A", List.of("B", "C"),
                "B", List.of("D"),
                "C", List.of("D", "E"),
                "D", List.of("F"),
                "E", List.of("F"),
                "F", List.of(),
                "X", List.of());

        System.out.println("A to F = " + shortestPath(graph, "A", "F"));
        System.out.println("A to X = " + shortestPath(graph, "A", "X"));
        System.out.println("A to A = " + shortestPath(graph, "A", "A"));
        System.out.println("missing = "
                + shortestPath(graph, "A", "MISSING"));
        System.out.println("null graph = "
                + shortestPath(null, "A", "F"));
    }
}

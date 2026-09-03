import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class Q08_BfsTraversal {

    public static List<String> bfs(
            Map<String, List<String>> graph, String start) {
        List<String> order = new ArrayList<>();
        Map<String, Integer> distances = traverse(graph, start, order);

        if (distances.isEmpty()) {
            return List.of();
        }
        return List.copyOf(order);
    }

    public static Map<String, Integer> distanceFrom(
            Map<String, List<String>> graph, String start) {
        Map<String, Integer> distances = traverse(
                graph, start, new ArrayList<>());
        return Collections.unmodifiableMap(new LinkedHashMap<>(distances));
    }

    private static Map<String, Integer> traverse(
            Map<String, List<String>> graph,
            String start,
            List<String> order) {
        Map<String, Integer> distances = new LinkedHashMap<>();

        if (graph == null || start == null || !graph.containsKey(start)) {
            return distances;
        }

        Queue<String> queue = new ArrayDeque<>();
        Set<String> visited = new LinkedHashSet<>();
        queue.offer(start);
        visited.add(start);
        distances.put(start, 0);

        while (!queue.isEmpty()) {
            String current = queue.poll();
            order.add(current);

            List<String> neighbors = graph.get(current);
            if (neighbors == null) {
                neighbors = List.of();
            }

            for (String neighbor : neighbors) {
                if (neighbor != null
                        && graph.containsKey(neighbor)
                        && visited.add(neighbor)) {
                    distances.put(neighbor, distances.get(current) + 1);
                    queue.offer(neighbor);
                }
            }
        }

        return distances;
    }

    public static void main(String[] args) {
        Map<String, List<String>> graph = new LinkedHashMap<>();
        graph.put("A", List.of("B", "C"));
        graph.put("B", List.of("A", "D"));
        graph.put("C", List.of("A", "D"));
        graph.put("D", List.of("B", "C"));
        graph.put("X", List.of());

        System.out.println("BFS = " + bfs(graph, "A"));
        System.out.println("distance = " + distanceFrom(graph, "A"));
        System.out.println("isolated = " + bfs(graph, "X"));
        System.out.println("missing = " + bfs(graph, "MISSING"));
        System.out.println("empty = " + distanceFrom(Map.of(), "A"));
        System.out.println("null = " + bfs(null, "A"));
    }
}

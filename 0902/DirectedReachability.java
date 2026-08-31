import java.util.ArrayDeque;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class DirectedReachability {

    public record Query(String from, String to) {
    }

    private final Map<String, Set<String>> adjacency = new LinkedHashMap<>();

    public boolean addVertex(String vertex) {
        String normalized = normalize(vertex);
        if (normalized == null) {
            return false;
        }
        return adjacency.putIfAbsent(
                normalized, new LinkedHashSet<>()) == null;
    }

    public boolean addEdge(String from, String to) {
        String source = normalize(from);
        String destination = normalize(to);

        if (source == null || destination == null
                || !adjacency.containsKey(source)
                || !adjacency.containsKey(destination)) {
            return false;
        }
        return adjacency.get(source).add(destination);
    }

    public boolean reachable(String from, String to) {
        String source = normalize(from);
        String target = normalize(to);

        if (source == null || target == null
                || !adjacency.containsKey(source)
                || !adjacency.containsKey(target)) {
            return false;
        }

        Queue<String> queue = new ArrayDeque<>();
        Set<String> visited = new LinkedHashSet<>();
        queue.offer(source);
        visited.add(source);

        while (!queue.isEmpty()) {
            String current = queue.poll();
            if (current.equals(target)) {
                return true;
            }

            for (String neighbor : adjacency.get(current)) {
                if (visited.add(neighbor)) {
                    queue.offer(neighbor);
                }
            }
        }
        return false;
    }

    public Map<Query, Boolean> runQueries(List<Query> queries) {
        Map<Query, Boolean> results = new LinkedHashMap<>();

        if (queries != null) {
            for (Query query : queries) {
                if (query != null) {
                    results.put(query, reachable(query.from(), query.to()));
                }
            }
        }
        return results;
    }

    private static String normalize(String vertex) {
        if (vertex == null || vertex.isBlank()) {
            return null;
        }
        return vertex.trim().toUpperCase();
    }

    public static void main(String[] args) {
        DirectedReachability graph = new DirectedReachability();

        for (String vertex : List.of("A", "B", "C", "D", "X")) {
            graph.addVertex(vertex);
        }
        graph.addEdge("A", "B");
        graph.addEdge("B", "C");
        graph.addEdge("C", "A");
        graph.addEdge("C", "D");

        List<Query> queries = List.of(
                new Query("A", "D"),
                new Query("D", "A"),
                new Query("X", "X"),
                new Query("A", "MISSING"));

        for (Map.Entry<Query, Boolean> entry
                : graph.runQueries(queries).entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
        System.out.println("empty query list = "
                + graph.runQueries(List.of()));
        System.out.println("null query list = " + graph.runQueries(null));
    }
}

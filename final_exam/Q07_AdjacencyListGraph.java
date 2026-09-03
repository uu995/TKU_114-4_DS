import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Q07_AdjacencyListGraph {

    private final Map<String, Set<String>> adjacency = new LinkedHashMap<>();
    private int edgeCount;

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
                || source.equals(destination)
                || !adjacency.containsKey(source)
                || !adjacency.containsKey(destination)
                || !adjacency.get(source).add(destination)) {
            return false;
        }

        edgeCount++;
        return true;
    }

    public boolean removeEdge(String from, String to) {
        String source = normalize(from);
        String destination = normalize(to);

        if (source == null || destination == null
                || !adjacency.containsKey(source)
                || !adjacency.get(source).remove(destination)) {
            return false;
        }

        edgeCount--;
        return true;
    }

    public List<String> outgoing(String vertex) {
        String normalized = normalize(vertex);
        Set<String> result = normalized == null
                ? null : adjacency.get(normalized);

        if (result == null) {
            return List.of();
        }
        return List.copyOf(new ArrayList<>(result));
    }

    public int inDegree(String vertex) {
        String normalized = normalize(vertex);
        if (normalized == null || !adjacency.containsKey(normalized)) {
            return 0;
        }

        int result = 0;
        for (Set<String> neighbors : adjacency.values()) {
            if (neighbors.contains(normalized)) {
                result++;
            }
        }
        return result;
    }

    public int edgeCount() {
        return edgeCount;
    }

    private static String normalize(String vertex) {
        if (vertex == null || vertex.isBlank()) {
            return null;
        }
        return vertex.trim();
    }

    public static void main(String[] args) {
        Q07_AdjacencyListGraph graph = new Q07_AdjacencyListGraph();

        for (String vertex : List.of("A", "B", "C", "D")) {
            graph.addVertex(vertex);
        }
        graph.addEdge("A", "B");
        graph.addEdge("A", "C");
        graph.addEdge("C", "B");

        System.out.println("duplicate = " + graph.addEdge("A", "B"));
        System.out.println("self-loop = " + graph.addEdge("A", "A"));
        System.out.println("missing = " + graph.addEdge("A", "X"));
        System.out.println("A outgoing = " + graph.outgoing("A"));
        System.out.println("B outgoing = " + graph.outgoing("B"));
        System.out.println("B in-degree = " + graph.inDegree("B"));
        System.out.println("missing outgoing = " + graph.outgoing("X"));
        System.out.println("edge count = " + graph.edgeCount());
        System.out.println("remove A-B = " + graph.removeEdge("A", "B"));
        System.out.println("remove missing = " + graph.removeEdge("A", "B"));
    }
}

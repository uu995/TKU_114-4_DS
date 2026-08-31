import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class NetworkComponents {

    private final Map<String, Set<String>> adjacency = new LinkedHashMap<>();

    public boolean addVertex(String vertex) {
        String normalized = normalize(vertex);
        if (normalized == null) {
            return false;
        }
        return adjacency.putIfAbsent(
                normalized, new LinkedHashSet<>()) == null;
    }

    public boolean addEdge(String first, String second) {
        String firstVertex = normalize(first);
        String secondVertex = normalize(second);

        if (firstVertex == null || secondVertex == null
                || firstVertex.equals(secondVertex)
                || !adjacency.containsKey(firstVertex)
                || !adjacency.containsKey(secondVertex)) {
            return false;
        }

        boolean changed = adjacency.get(firstVertex).add(secondVertex);
        adjacency.get(secondVertex).add(firstVertex);
        return changed;
    }

    public List<List<String>> components() {
        List<List<String>> result = new ArrayList<>();
        Set<String> visited = new LinkedHashSet<>();

        for (String start : adjacency.keySet()) {
            if (visited.contains(start)) {
                continue;
            }

            List<String> component = new ArrayList<>();
            Queue<String> queue = new ArrayDeque<>();
            queue.offer(start);
            visited.add(start);

            while (!queue.isEmpty()) {
                String current = queue.poll();
                component.add(current);

                for (String neighbor : adjacency.get(current)) {
                    if (visited.add(neighbor)) {
                        queue.offer(neighbor);
                    }
                }
            }
            result.add(List.copyOf(component));
        }

        return List.copyOf(result);
    }

    public int componentCount() {
        return components().size();
    }

    public List<String> largestComponent() {
        List<String> largest = List.of();

        for (List<String> component : components()) {
            if (component.size() > largest.size()) {
                largest = component;
            }
        }
        return largest;
    }

    private static String normalize(String vertex) {
        if (vertex == null || vertex.isBlank()) {
            return null;
        }
        return vertex.trim().toUpperCase();
    }

    public static void main(String[] args) {
        NetworkComponents network = new NetworkComponents();

        for (String vertex : List.of("A", "B", "C", "D", "E", "F")) {
            network.addVertex(vertex);
        }
        network.addEdge("A", "B");
        network.addEdge("B", "C");
        network.addEdge("D", "E");

        System.out.println("components = " + network.components());
        System.out.println("component count = " + network.componentCount());
        System.out.println("largest component = "
                + network.largestComponent());

        NetworkComponents empty = new NetworkComponents();
        System.out.println("empty components = " + empty.components());
        System.out.println("empty largest = " + empty.largestComponent());
    }
}

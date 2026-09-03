import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Q09_DfsPathSearch {

    public static List<String> dfs(
            Map<String, List<String>> graph, String start) {
        if (!validVertex(graph, start)) {
            return List.of();
        }

        List<String> result = new ArrayList<>();
        visit(graph, start, new LinkedHashSet<>(), result);
        return List.copyOf(result);
    }

    public static boolean reachable(
            Map<String, List<String>> graph,
            String start,
            String target) {
        if (!validVertex(graph, start) || !validVertex(graph, target)) {
            return false;
        }

        return search(graph, start, target, new LinkedHashSet<>());
    }

    private static void visit(
            Map<String, List<String>> graph,
            String current,
            Set<String> visited,
            List<String> result) {
        if (!visited.add(current)) {
            return;
        }

        result.add(current);
        for (String neighbor : safeNeighbors(graph, current)) {
            if (neighbor != null && graph.containsKey(neighbor)) {
                visit(graph, neighbor, visited, result);
            }
        }
    }

    private static boolean search(
            Map<String, List<String>> graph,
            String current,
            String target,
            Set<String> visited) {
        if (current.equals(target)) {
            return true;
        }
        if (!visited.add(current)) {
            return false;
        }

        for (String neighbor : safeNeighbors(graph, current)) {
            if (neighbor != null
                    && graph.containsKey(neighbor)
                    && search(graph, neighbor, target, visited)) {
                return true;
            }
        }
        return false;
    }

    private static List<String> safeNeighbors(
            Map<String, List<String>> graph, String vertex) {
        List<String> neighbors = graph.get(vertex);
        return neighbors == null ? List.of() : neighbors;
    }

    private static boolean validVertex(
            Map<String, List<String>> graph, String vertex) {
        return graph != null
                && vertex != null
                && graph.containsKey(vertex);
    }

    public static void main(String[] args) {
        Map<String, List<String>> graph = Map.of(
                "A", List.of("B", "C"),
                "B", List.of("D"),
                "C", List.of("D"),
                "D", List.of("A"),
                "X", List.of());

        System.out.println("DFS = " + dfs(graph, "A"));
        System.out.println("A reaches D = " + reachable(graph, "A", "D"));
        System.out.println("D reaches C = " + reachable(graph, "D", "C"));
        System.out.println("X reaches X = " + reachable(graph, "X", "X"));
        System.out.println("missing = "
                + reachable(graph, "A", "MISSING"));
        System.out.println("empty DFS = " + dfs(Map.of(), "A"));
        System.out.println("null DFS = " + dfs(null, "A"));
    }
}

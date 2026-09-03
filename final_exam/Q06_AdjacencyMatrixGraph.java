import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Q06_AdjacencyMatrixGraph {

    private final List<String> vertices;
    private final boolean[][] edges;

    public Q06_AdjacencyMatrixGraph(List<String> vertices) {
        List<String> validVertices = new ArrayList<>();
        Set<String> unique = new HashSet<>();

        if (vertices != null) {
            for (String vertex : vertices) {
                String normalized = normalize(vertex);
                if (normalized != null && unique.add(normalized)) {
                    validVertices.add(normalized);
                }
            }
        }

        this.vertices = List.copyOf(validVertices);
        this.edges = new boolean[validVertices.size()][validVertices.size()];
    }

    public boolean addEdge(String first, String second) {
        int firstIndex = indexOf(first);
        int secondIndex = indexOf(second);

        if (firstIndex < 0 || secondIndex < 0
                || firstIndex == secondIndex
                || edges[firstIndex][secondIndex]) {
            return false;
        }

        edges[firstIndex][secondIndex] = true;
        edges[secondIndex][firstIndex] = true;
        return true;
    }

    public boolean removeEdge(String first, String second) {
        int firstIndex = indexOf(first);
        int secondIndex = indexOf(second);

        if (firstIndex < 0 || secondIndex < 0
                || !edges[firstIndex][secondIndex]) {
            return false;
        }

        edges[firstIndex][secondIndex] = false;
        edges[secondIndex][firstIndex] = false;
        return true;
    }

    public boolean hasEdge(String first, String second) {
        int firstIndex = indexOf(first);
        int secondIndex = indexOf(second);
        return firstIndex >= 0
                && secondIndex >= 0
                && edges[firstIndex][secondIndex];
    }

    public int degree(String vertex) {
        int row = indexOf(vertex);
        if (row < 0) {
            return 0;
        }

        int result = 0;
        for (boolean connected : edges[row]) {
            if (connected) {
                result++;
            }
        }
        return result;
    }

    public List<String> neighbors(String vertex) {
        int row = indexOf(vertex);
        if (row < 0) {
            return List.of();
        }

        List<String> result = new ArrayList<>();
        for (int column = 0; column < vertices.size(); column++) {
            if (edges[row][column]) {
                result.add(vertices.get(column));
            }
        }
        return List.copyOf(result);
    }

    private int indexOf(String vertex) {
        String normalized = normalize(vertex);
        return normalized == null ? -1 : vertices.indexOf(normalized);
    }

    private static String normalize(String vertex) {
        if (vertex == null || vertex.isBlank()) {
            return null;
        }
        return vertex.trim();
    }

    public static void main(String[] args) {
        Q06_AdjacencyMatrixGraph graph = new Q06_AdjacencyMatrixGraph(
                List.of("A", "B", "C", "D"));

        System.out.println("add A-B = " + graph.addEdge("A", "B"));
        graph.addEdge("A", "C");
        graph.addEdge("C", "D");
        System.out.println("duplicate = " + graph.addEdge("A", "B"));
        System.out.println("self-loop = " + graph.addEdge("A", "A"));
        System.out.println("missing add = " + graph.addEdge("A", "X"));
        System.out.println("A-B = " + graph.hasEdge("A", "B"));
        System.out.println("A neighbors = " + graph.neighbors("A"));
        System.out.println("C degree = " + graph.degree("C"));
        System.out.println("missing neighbors = " + graph.neighbors("X"));
        System.out.println("remove A-B = " + graph.removeEdge("A", "B"));
        System.out.println("remove missing = " + graph.removeEdge("A", "B"));
    }
}

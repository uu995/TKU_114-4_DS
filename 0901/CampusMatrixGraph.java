import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CampusMatrixGraph {

    private final List<String> locations;
    private final boolean[][] edges;
    private int edgeCount;

    public CampusMatrixGraph(List<String> locations) {
        if (locations == null || locations.isEmpty()) {
            throw new IllegalArgumentException("locations must not be empty");
        }

        List<String> normalized = new ArrayList<>();
        Set<String> unique = new HashSet<>();

        for (String location : locations) {
            if (location == null || location.isBlank()) {
                throw new IllegalArgumentException("location must not be blank");
            }

            String value = location.trim();
            if (!unique.add(value)) {
                throw new IllegalArgumentException("duplicate location: " + value);
            }
            normalized.add(value);
        }

        this.locations = List.copyOf(normalized);
        this.edges = new boolean[locations.size()][locations.size()];
    }

    public boolean addEdge(String first, String second) {
        int firstIndex = indexOf(first);
        int secondIndex = indexOf(second);

        if (firstIndex == secondIndex || edges[firstIndex][secondIndex]) {
            return false;
        }

        edges[firstIndex][secondIndex] = true;
        edges[secondIndex][firstIndex] = true;
        edgeCount++;
        return true;
    }

    public boolean removeEdge(String first, String second) {
        int firstIndex = indexOf(first);
        int secondIndex = indexOf(second);

        if (!edges[firstIndex][secondIndex]) {
            return false;
        }

        edges[firstIndex][secondIndex] = false;
        edges[secondIndex][firstIndex] = false;
        edgeCount--;
        return true;
    }

    public int degree(String location) {
        int row = indexOf(location);
        int degree = 0;

        for (boolean connected : edges[row]) {
            if (connected) {
                degree++;
            }
        }
        return degree;
    }

    public List<String> neighbors(String location) {
        int row = indexOf(location);
        List<String> result = new ArrayList<>();

        for (int column = 0; column < locations.size(); column++) {
            if (edges[row][column]) {
                result.add(locations.get(column));
            }
        }
        return result;
    }

    public int edgeCount() {
        return edgeCount;
    }

    private int indexOf(String location) {
        if (location == null) {
            throw new IllegalArgumentException("unknown location: null");
        }

        int index = locations.indexOf(location.trim());
        if (index < 0) {
            throw new IllegalArgumentException("unknown location: " + location);
        }
        return index;
    }

    public static void main(String[] args) {
        CampusMatrixGraph graph = new CampusMatrixGraph(
                List.of("Library", "Gym", "Dorm", "Classroom"));

        System.out.println("add Library-Gym = "
                + graph.addEdge("Library", "Gym"));
        graph.addEdge("Library", "Classroom");
        graph.addEdge("Gym", "Dorm");
        System.out.println("duplicate = "
                + graph.addEdge("Library", "Gym"));
        System.out.println("self edge = "
                + graph.addEdge("Library", "Library"));
        System.out.println("Library neighbors = "
                + graph.neighbors("Library"));
        System.out.println("Library degree = " + graph.degree("Library"));
        System.out.println("edge count = " + graph.edgeCount());
        System.out.println("remove Library-Gym = "
                + graph.removeEdge("Library", "Gym"));
        System.out.println("remove missing = "
                + graph.removeEdge("Library", "Gym"));
        System.out.println("edge count = " + graph.edgeCount());
    }
}

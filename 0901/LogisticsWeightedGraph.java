import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class LogisticsWeightedGraph {

    public record Route(String destination, int cost) {
    }

    private final Map<String, Map<String, Integer>> routes =
            new LinkedHashMap<>();

    public boolean addVertex(String vertex) {
        String normalized = normalize(vertex);
        if (normalized == null) {
            return false;
        }
        return routes.putIfAbsent(normalized, new LinkedHashMap<>()) == null;
    }

    public boolean addEdge(String from, String to, int cost) {
        String source = normalize(from);
        String destination = normalize(to);

        if (!validEdgeInput(source, destination, cost)
                || routes.get(source).containsKey(destination)) {
            return false;
        }

        routes.get(source).put(destination, cost);
        return true;
    }

    public boolean updateEdge(String from, String to, int newCost) {
        String source = normalize(from);
        String destination = normalize(to);

        if (!validEdgeInput(source, destination, newCost)
                || !routes.get(source).containsKey(destination)) {
            return false;
        }

        routes.get(source).put(destination, newCost);
        return true;
    }

    public boolean removeEdge(String from, String to) {
        String source = normalize(from);
        String destination = normalize(to);

        if (source == null || destination == null
                || !routes.containsKey(source)) {
            return false;
        }
        return routes.get(source).remove(destination) != null;
    }

    public Integer getCost(String from, String to) {
        String source = normalize(from);
        String destination = normalize(to);

        if (source == null || destination == null
                || !routes.containsKey(source)) {
            return null;
        }
        return routes.get(source).get(destination);
    }

    public List<Route> outgoingFrom(String vertex) {
        String normalized = normalize(vertex);
        if (normalized == null || !routes.containsKey(normalized)) {
            return List.of();
        }

        List<Route> result = new ArrayList<>();
        for (Map.Entry<String, Integer> entry
                : routes.get(normalized).entrySet()) {
            result.add(new Route(entry.getKey(), entry.getValue()));
        }
        result.sort((first, second) ->
                first.destination().compareTo(second.destination()));
        return result;
    }

    private boolean validEdgeInput(
            String source, String destination, int cost) {
        return source != null
                && destination != null
                && cost >= 0
                && routes.containsKey(source)
                && routes.containsKey(destination);
    }

    private static String normalize(String vertex) {
        if (vertex == null || vertex.isBlank()) {
            return null;
        }
        return vertex.trim().toUpperCase();
    }

    public static void main(String[] args) {
        LogisticsWeightedGraph graph = new LogisticsWeightedGraph();

        for (String vertex : List.of("Taipei", "Taichung", "Kaohsiung")) {
            graph.addVertex(vertex);
        }

        System.out.println("add Taipei-Taichung = "
                + graph.addEdge("Taipei", "Taichung", 500));
        graph.addEdge("Taipei", "Kaohsiung", 900);
        graph.addEdge("Taichung", "Kaohsiung", 450);

        System.out.println("duplicate edge = "
                + graph.addEdge("Taipei", "Taichung", 600));
        System.out.println("negative cost = "
                + graph.addEdge("Taichung", "Taipei", -1));
        System.out.println("missing vertex = "
                + graph.addEdge("Taipei", "Hualien", 300));
        System.out.println("update edge = "
                + graph.updateEdge("Taipei", "Taichung", 480));
        System.out.println("cost = "
                + graph.getCost("Taipei", "Taichung"));
        System.out.println("Taipei routes = "
                + graph.outgoingFrom("Taipei"));
        System.out.println("remove edge = "
                + graph.removeEdge("Taipei", "Kaohsiung"));
        System.out.println("remove missing = "
                + graph.removeEdge("Taipei", "Kaohsiung"));
    }
}

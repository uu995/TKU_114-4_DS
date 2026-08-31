import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class MetroTransferPath {

    public record PathResult(List<String> stations, int edgeCount) {
    }

    private final Map<String, Set<String>> adjacency = new LinkedHashMap<>();

    public boolean addStation(String station) {
        String normalized = normalize(station);
        if (normalized == null) {
            return false;
        }
        return adjacency.putIfAbsent(
                normalized, new LinkedHashSet<>()) == null;
    }

    public boolean addConnection(String first, String second) {
        String firstStation = normalize(first);
        String secondStation = normalize(second);

        if (firstStation == null || secondStation == null
                || firstStation.equals(secondStation)
                || !adjacency.containsKey(firstStation)
                || !adjacency.containsKey(secondStation)) {
            return false;
        }

        boolean changed = adjacency.get(firstStation).add(secondStation);
        adjacency.get(secondStation).add(firstStation);
        return changed;
    }

    public PathResult shortestPath(String start, String target) {
        String source = normalize(start);
        String destination = normalize(target);

        if (source == null || destination == null
                || !adjacency.containsKey(source)
                || !adjacency.containsKey(destination)) {
            return new PathResult(List.of(), -1);
        }

        Queue<String> queue = new ArrayDeque<>();
        Set<String> visited = new LinkedHashSet<>();
        Map<String, String> previous = new HashMap<>();
        queue.offer(source);
        visited.add(source);

        while (!queue.isEmpty()) {
            String current = queue.poll();
            if (current.equals(destination)) {
                break;
            }

            for (String neighbor : adjacency.get(current)) {
                if (visited.add(neighbor)) {
                    previous.put(neighbor, current);
                    queue.offer(neighbor);
                }
            }
        }

        if (!visited.contains(destination)) {
            return new PathResult(List.of(), -1);
        }

        List<String> path = new ArrayList<>();
        for (String station = destination;
                station != null;
                station = previous.get(station)) {
            path.add(station);
        }
        Collections.reverse(path);
        return new PathResult(List.copyOf(path), path.size() - 1);
    }

    private static String normalize(String station) {
        if (station == null || station.isBlank()) {
            return null;
        }
        return station.trim().toUpperCase();
    }

    public static void main(String[] args) {
        MetroTransferPath metro = new MetroTransferPath();

        for (String station : List.of("A", "B", "C", "D", "E", "X")) {
            metro.addStation(station);
        }
        metro.addConnection("A", "B");
        metro.addConnection("A", "C");
        metro.addConnection("B", "D");
        metro.addConnection("C", "D");
        metro.addConnection("D", "E");

        System.out.println("A to E = " + metro.shortestPath("A", "E"));
        System.out.println("A to A = " + metro.shortestPath("A", "A"));
        System.out.println("A to X = " + metro.shortestPath("A", "X"));
        System.out.println("missing = "
                + metro.shortestPath("A", "MISSING"));
    }
}

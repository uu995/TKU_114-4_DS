import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class CampusNavigationSystem {

    public record Location(String id, String name) {

        public Location {
            if (id == null || id.isBlank()) {
                throw new IllegalArgumentException("id must not be blank");
            }
            if (name == null || name.isBlank()) {
                throw new IllegalArgumentException("name must not be blank");
            }
            id = id.trim().toUpperCase();
            name = name.trim();
        }
    }

    private final Map<String, Location> locations = new HashMap<>();
    private final Map<String, Set<String>> roads = new HashMap<>();

    public boolean addLocation(Location location) {
        if (location == null || locations.containsKey(location.id())) {
            return false;
        }

        locations.put(location.id(), location);
        roads.put(location.id(), new LinkedHashSet<>());
        return true;
    }

    public Location findLocation(String id) {
        String normalized = normalizeId(id);
        return normalized == null ? null : locations.get(normalized);
    }

    public boolean addRoad(String firstId, String secondId) {
        String first = normalizeId(firstId);
        String second = normalizeId(secondId);

        if (first == null || second == null || first.equals(second)
                || !locations.containsKey(first)
                || !locations.containsKey(second)) {
            return false;
        }

        boolean changed = roads.get(first).add(second);
        roads.get(second).add(first);
        return changed;
    }

    public List<Location> shortestPath(String startId, String targetId) {
        String start = normalizeId(startId);
        String target = normalizeId(targetId);

        if (start == null || target == null
                || !locations.containsKey(start)
                || !locations.containsKey(target)) {
            return List.of();
        }

        Queue<String> queue = new ArrayDeque<>();
        Set<String> visited = new LinkedHashSet<>();
        Map<String, String> previous = new HashMap<>();
        queue.offer(start);
        visited.add(start);

        while (!queue.isEmpty()) {
            String current = queue.poll();
            if (current.equals(target)) {
                break;
            }

            for (String neighbor : roads.get(current)) {
                if (visited.add(neighbor)) {
                    previous.put(neighbor, current);
                    queue.offer(neighbor);
                }
            }
        }

        if (!visited.contains(target)) {
            return List.of();
        }

        List<Location> path = new ArrayList<>();
        for (String id = target; id != null; id = previous.get(id)) {
            path.add(locations.get(id));
        }
        Collections.reverse(path);
        return path;
    }

    private static String normalizeId(String id) {
        if (id == null || id.isBlank()) {
            return null;
        }
        return id.trim().toUpperCase();
    }

    public static void main(String[] args) {
        CampusNavigationSystem system = new CampusNavigationSystem();

        system.addLocation(new Location("LIB", "Library"));
        system.addLocation(new Location("GYM", "Gym"));
        system.addLocation(new Location("CLS", "Classroom"));
        system.addLocation(new Location("CAF", "Cafeteria"));
        system.addLocation(new Location("DORM", "Dormitory"));

        system.addRoad("LIB", "GYM");
        system.addRoad("LIB", "CLS");
        system.addRoad("GYM", "CAF");
        system.addRoad("CLS", "CAF");

        System.out.println("find LIB = " + system.findLocation("lib"));
        System.out.println("duplicate location = "
                + system.addLocation(new Location("LIB", "Other")));
        System.out.println("LIB to CAF = "
                + system.shortestPath("LIB", "CAF"));
        System.out.println("LIB to LIB = "
                + system.shortestPath("LIB", "LIB"));
        System.out.println("LIB to DORM = "
                + system.shortestPath("LIB", "DORM"));
        System.out.println("missing = "
                + system.shortestPath("LIB", "NONE"));
    }
}

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;

public class Q12_CampusDispatchSystem {

    public record Request(
            String id, String location, int priority, long sequence) {
    }

    private final Map<String, Set<String>> roads = new LinkedHashMap<>();
    private final Map<String, Request> requestsById = new HashMap<>();
    private final PriorityQueue<Request> pendingRequests;

    public Q12_CampusDispatchSystem() {
        Comparator<Request> order = Comparator
                .comparingInt(Request::priority)
                .thenComparingLong(Request::sequence)
                .thenComparing(Request::id);
        pendingRequests = new PriorityQueue<>(order);
    }

    public boolean addLocation(String location) {
        String normalized = normalize(location);
        if (normalized == null) {
            return false;
        }

        return roads.putIfAbsent(
                normalized, new LinkedHashSet<>()) == null;
    }

    public boolean addRoad(String first, String second) {
        String firstLocation = normalize(first);
        String secondLocation = normalize(second);

        if (firstLocation == null || secondLocation == null
                || firstLocation.equals(secondLocation)
                || !roads.containsKey(firstLocation)
                || !roads.containsKey(secondLocation)) {
            return false;
        }

        boolean changed = roads.get(firstLocation).add(secondLocation);
        roads.get(secondLocation).add(firstLocation);
        return changed;
    }

    public boolean submit(Request request) {
        if (request == null) {
            return false;
        }

        String id = normalize(request.id());
        String location = normalize(request.location());

        if (id == null || location == null
                || !roads.containsKey(location)
                || requestsById.containsKey(id)) {
            return false;
        }

        Request normalizedRequest = new Request(
                id, location, request.priority(), request.sequence());
        requestsById.put(id, normalizedRequest);
        pendingRequests.offer(normalizedRequest);
        return true;
    }

    public Request nextReachable(String serviceCenter) {
        String center = normalize(serviceCenter);
        if (center == null || !roads.containsKey(center)) {
            return null;
        }

        List<Request> unreachable = new ArrayList<>();
        Request selected = null;

        while (!pendingRequests.isEmpty()) {
            Request candidate = pendingRequests.poll();
            if (isReachable(center, candidate.location())) {
                selected = candidate;
                requestsById.remove(candidate.id());
                break;
            }
            unreachable.add(candidate);
        }

        pendingRequests.addAll(unreachable);
        return selected;
    }

    public List<String> route(String start, String target) {
        String source = normalize(start);
        String destination = normalize(target);

        if (source == null || destination == null
                || !roads.containsKey(source)
                || !roads.containsKey(destination)) {
            return List.of();
        }

        Queue<String> queue = new ArrayDeque<>();
        Set<String> visited = new LinkedHashSet<>();
        Map<String, String> predecessor = new HashMap<>();
        queue.offer(source);
        visited.add(source);

        while (!queue.isEmpty()) {
            String current = queue.poll();
            if (current.equals(destination)) {
                break;
            }

            for (String neighbor : roads.get(current)) {
                if (visited.add(neighbor)) {
                    predecessor.put(neighbor, current);
                    queue.offer(neighbor);
                }
            }
        }

        if (!visited.contains(destination)) {
            return List.of();
        }

        List<String> path = new ArrayList<>();
        for (String location = destination;
                location != null;
                location = predecessor.get(location)) {
            path.add(location);
        }
        Collections.reverse(path);
        return List.copyOf(path);
    }

    public int pendingCount() {
        return requestsById.size();
    }

    private boolean isReachable(String start, String target) {
        return !route(start, target).isEmpty();
    }

    private static String normalize(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return value.trim().toUpperCase();
    }

    public static void main(String[] args) {
        Q12_CampusDispatchSystem system = new Q12_CampusDispatchSystem();

        for (String location : List.of("CENTER", "LIB", "GYM", "DORM")) {
            system.addLocation(location);
        }
        system.addRoad("CENTER", "LIB");
        system.addRoad("LIB", "GYM");

        system.submit(new Request("R1", "DORM", 1, 1));
        system.submit(new Request("R2", "GYM", 2, 2));
        system.submit(new Request("R3", "LIB", 2, 1));

        System.out.println("duplicate request = "
                + system.submit(new Request("r2", "LIB", 0, 0)));
        System.out.println("unknown location = "
                + system.submit(new Request("R4", "NONE", 1, 1)));
        System.out.println("route CENTER-GYM = "
                + system.route("CENTER", "GYM"));
        System.out.println("route CENTER-DORM = "
                + system.route("CENTER", "DORM"));
        System.out.println("first reachable = "
                + system.nextReachable("CENTER"));
        System.out.println("second reachable = "
                + system.nextReachable("CENTER"));
        System.out.println("unreachable remains = " + system.pendingCount());
        System.out.println("missing center = "
                + system.nextReachable("NONE"));
    }
}

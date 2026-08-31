import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class ServiceRequestSystem {

    public record ServiceRequest(String id, String description,
            int priority, long createdOrder) {

        public ServiceRequest {
            if (id == null || id.isBlank()) {
                throw new IllegalArgumentException("id must not be blank");
            }
            id = id.trim().toUpperCase();
            description = description == null ? "" : description.trim();
        }
    }

    private final Map<String, ServiceRequest> requestsById = new HashMap<>();
    private final PriorityQueue<ServiceRequest> pendingRequests;

    public ServiceRequestSystem() {
        Comparator<ServiceRequest> order = Comparator
                .comparingInt(ServiceRequest::priority)
                .reversed()
                .thenComparingLong(ServiceRequest::createdOrder)
                .thenComparing(ServiceRequest::id);
        pendingRequests = new PriorityQueue<>(order);
    }

    public boolean add(ServiceRequest request) {
        if (request == null || requestsById.containsKey(request.id())) {
            return false;
        }

        requestsById.put(request.id(), request);
        pendingRequests.offer(request);
        return true;
    }

    public ServiceRequest find(String id) {
        String normalized = normalizeId(id);
        return normalized == null ? null : requestsById.get(normalized);
    }

    public ServiceRequest peekNext() {
        return pendingRequests.peek();
    }

    public ServiceRequest takeNext() {
        ServiceRequest next = pendingRequests.poll();
        if (next != null) {
            requestsById.remove(next.id());
        }
        return next;
    }

    public boolean cancel(String id) {
        String normalized = normalizeId(id);
        if (normalized == null) {
            return false;
        }

        ServiceRequest request = requestsById.remove(normalized);
        if (request == null) {
            return false;
        }

        boolean removedFromQueue = pendingRequests.remove(request);
        if (!removedFromQueue) {
            requestsById.put(normalized, request);
            return false;
        }
        return true;
    }

    public int size() {
        return requestsById.size();
    }

    public boolean isConsistent() {
        if (requestsById.size() != pendingRequests.size()) {
            return false;
        }

        for (ServiceRequest request : pendingRequests) {
            if (requestsById.get(request.id()) != request) {
                return false;
            }
        }
        return true;
    }

    private static String normalizeId(String id) {
        if (id == null || id.isBlank()) {
            return null;
        }
        return id.trim().toUpperCase();
    }

    public static void main(String[] args) {
        ServiceRequestSystem system = new ServiceRequestSystem();

        system.add(new ServiceRequest("R01", "Normal request", 2, 1));
        system.add(new ServiceRequest("R02", "Urgent request", 5, 2));
        system.add(new ServiceRequest("R03", "Earlier urgent", 5, 1));

        System.out.println("duplicate = "
                + system.add(new ServiceRequest("R01", "Other", 9, 9)));
        System.out.println("find R02 = " + system.find("R02"));
        System.out.println("next = " + system.peekNext());
        System.out.println("cancel R02 = " + system.cancel("R02"));
        System.out.println("find cancelled = " + system.find("R02"));
        System.out.println("consistent = " + system.isConsistent());
        System.out.println("take next = " + system.takeNext());
        System.out.println("take next = " + system.takeNext());
        System.out.println("empty take = " + system.takeNext());
        System.out.println("size = " + system.size());
        System.out.println("consistent = " + system.isConsistent());
    }
}

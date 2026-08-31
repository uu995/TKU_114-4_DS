import java.util.ArrayList;
import java.util.List;

public class DataStructureDecisionReport {

    public enum Requirement {
        INDEX_ACCESS,
        APPEND_AT_END,
        FIFO_PROCESSING,
        LIFO_UNDO,
        SORTED_SEARCH,
        SORTED_RANGE,
        MIN_PRIORITY,
        MAX_PRIORITY,
        KEY_LOOKUP,
        UNIQUE_MEMBERSHIP,
        DENSE_EDGE_CHECK,
        SPARSE_GRAPH_TRAVERSAL
    }

    public record Decision(String structure, String reason, String bigO) {
    }

    public static Decision decide(Requirement requirement) {
        if (requirement == null) {
            return new Decision("UNKNOWN", "requirement is missing", "N/A");
        }

        return switch (requirement) {
            case INDEX_ACCESS -> new Decision(
                    "ArrayList", "direct access by index", "get O(1)");
            case APPEND_AT_END -> new Decision(
                    "ArrayList", "efficient sequential append", "amortized O(1)");
            case FIFO_PROCESSING -> new Decision(
                    "ArrayDeque as Queue", "first item leaves first",
                    "offer/poll O(1)");
            case LIFO_UNDO -> new Decision(
                    "ArrayDeque as Stack", "latest action is undone first",
                    "push/pop O(1)");
            case SORTED_SEARCH -> new Decision(
                    "TreeMap", "keys remain sorted", "O(log n)");
            case SORTED_RANGE -> new Decision(
                    "TreeMap", "supports ordered range queries", "O(log n + k)");
            case MIN_PRIORITY -> new Decision(
                    "PriorityQueue", "smallest item is always at the head",
                    "peek O(1), add/poll O(log n)");
            case MAX_PRIORITY -> new Decision(
                    "PriorityQueue with reverse comparator",
                    "largest item is always at the head",
                    "peek O(1), add/poll O(log n)");
            case KEY_LOOKUP -> new Decision(
                    "HashMap", "direct lookup by key", "average O(1)");
            case UNIQUE_MEMBERSHIP -> new Decision(
                    "HashSet", "stores unique values and tests membership",
                    "average O(1)");
            case DENSE_EDGE_CHECK -> new Decision(
                    "Graph adjacency matrix", "constant-time edge lookup",
                    "edge check O(1), space O(V^2)");
            case SPARSE_GRAPH_TRAVERSAL -> new Decision(
                    "Graph adjacency list", "stores only existing edges",
                    "BFS/DFS O(V+E)");
        };
    }

    public static List<String> createReport(List<Requirement> requirements) {
        List<String> report = new ArrayList<>();

        if (requirements != null) {
            for (Requirement requirement : requirements) {
                Decision decision = decide(requirement);
                report.add(String.valueOf(requirement)
                        + " -> " + decision.structure()
                        + " | " + decision.reason()
                        + " | " + decision.bigO());
            }
        }
        return report;
    }

    public static void main(String[] args) {
        List<Requirement> requirements = List.of(Requirement.values());

        for (String line : createReport(requirements)) {
            System.out.println(line);
        }
        System.out.println("null requirement -> " + decide(null));
        System.out.println("empty report -> " + createReport(List.of()));
        System.out.println("null report -> " + createReport(null));
    }
}

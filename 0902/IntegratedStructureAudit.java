import java.util.ArrayList;
import java.util.List;

public class IntegratedStructureAudit {

    public enum Structure {
        LIST,
        QUEUE,
        BST,
        HEAP,
        HASH_TABLE,
        GRAPH
    }

    public enum Need {
        INDEX_ACCESS,
        FIFO,
        SORTED_RANGE,
        NEXT_PRIORITY,
        KEY_LOOKUP,
        RELATION_TRAVERSAL
    }

    public record Scenario(String description, Need need,
            Structure selected) {
    }

    public record AuditResult(boolean reasonable, String diagnosis) {
    }

    public static AuditResult audit(Scenario scenario) {
        if (scenario == null || scenario.need() == null
                || scenario.selected() == null) {
            return new AuditResult(false, "scenario information is incomplete");
        }

        Structure expected = expectedStructure(scenario.need());
        if (scenario.selected() == expected) {
            return new AuditResult(true,
                    "appropriate for " + operationAndCost(scenario.need()));
        }

        return new AuditResult(false,
                "use " + expected + " for "
                        + operationAndCost(scenario.need())
                        + ", not " + scenario.selected());
    }

    public static List<String> auditAll(List<Scenario> scenarios) {
        List<String> report = new ArrayList<>();

        if (scenarios != null) {
            for (Scenario scenario : scenarios) {
                AuditResult result = audit(scenario);
                String description = scenario == null
                        ? "null scenario" : scenario.description();
                report.add(description + " -> " + result.reasonable()
                        + " | " + result.diagnosis());
            }
        }
        return report;
    }

    private static Structure expectedStructure(Need need) {
        return switch (need) {
            case INDEX_ACCESS -> Structure.LIST;
            case FIFO -> Structure.QUEUE;
            case SORTED_RANGE -> Structure.BST;
            case NEXT_PRIORITY -> Structure.HEAP;
            case KEY_LOOKUP -> Structure.HASH_TABLE;
            case RELATION_TRAVERSAL -> Structure.GRAPH;
        };
    }

    private static String operationAndCost(Need need) {
        return switch (need) {
            case INDEX_ACCESS -> "index access O(1)";
            case FIFO -> "offer/poll O(1)";
            case SORTED_RANGE -> "balanced search O(log n) plus results";
            case NEXT_PRIORITY -> "peek O(1), add/remove O(log n)";
            case KEY_LOOKUP -> "average lookup O(1)";
            case RELATION_TRAVERSAL -> "BFS/DFS O(V+E)";
        };
    }

    public static void main(String[] args) {
        List<Scenario> scenarios = List.of(
                new Scenario("read item by position",
                        Need.INDEX_ACCESS, Structure.LIST),
                new Scenario("serve customers in arrival order",
                        Need.FIFO, Structure.QUEUE),
                new Scenario("query scores from 60 to 80",
                        Need.SORTED_RANGE, Structure.BST),
                new Scenario("take most urgent task",
                        Need.NEXT_PRIORITY, Structure.HEAP),
                new Scenario("find account by id",
                        Need.KEY_LOOKUP, Structure.HASH_TABLE),
                new Scenario("find a route between stations",
                        Need.RELATION_TRAVERSAL, Structure.GRAPH),
                new Scenario("incorrect linear scan for id",
                        Need.KEY_LOOKUP, Structure.LIST),
                new Scenario("incorrect sorting before every priority read",
                        Need.NEXT_PRIORITY, Structure.LIST));

        for (String line : auditAll(scenarios)) {
            System.out.println(line);
        }
        System.out.println("null scenario = " + audit(null));
        System.out.println("empty report = " + auditAll(List.of()));
        System.out.println("null report = " + auditAll(null));
    }
}

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class IterativeDfsTrace {

    public static List<String> traverse(
            Map<String, List<String>> graph, String start) {
        List<String> order = new ArrayList<>();

        if (graph == null || start == null || !graph.containsKey(start)) {
            System.out.println("no traversal result");
            return order;
        }

        ArrayDeque<String> stack = new ArrayDeque<>();
        Set<String> discovered = new LinkedHashSet<>();
        Set<String> visited = new LinkedHashSet<>();

        stack.push(start);
        discovered.add(start);
        printState("push " + start, stack, visited);

        while (!stack.isEmpty()) {
            String current = stack.pop();
            visited.add(current);
            order.add(current);
            printState("pop  " + current, stack, visited);

            List<String> neighbors = graph.getOrDefault(current, List.of());
            for (int index = neighbors.size() - 1; index >= 0; index--) {
                String neighbor = neighbors.get(index);

                if (graph.containsKey(neighbor)
                        && discovered.add(neighbor)) {
                    stack.push(neighbor);
                    printState("push " + neighbor, stack, visited);
                }
            }
        }

        return order;
    }

    private static void printState(String action, ArrayDeque<String> stack,
            Set<String> visited) {
        System.out.println(action + " stack=" + stack + " visited=" + visited);
    }

    public static void main(String[] args) {
        Map<String, List<String>> graph = Map.of(
                "A", List.of("B", "C"),
                "B", List.of("D"),
                "C", List.of("D"),
                "D", List.of("A"),
                "X", List.of());

        System.out.println("Traversal from A:");
        System.out.println("order=" + traverse(graph, "A"));
        System.out.println("\nIsolated vertex:");
        System.out.println("order=" + traverse(graph, "X"));
        System.out.println("\nMissing vertex:");
        System.out.println("order=" + traverse(graph, "MISSING"));
    }
}

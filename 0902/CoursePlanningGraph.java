import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CoursePlanningGraph {

    private final Map<String, Set<String>> subsequentCourses =
            new LinkedHashMap<>();

    public boolean addCourse(String course) {
        String normalized = normalize(course);
        if (normalized == null) {
            return false;
        }
        return subsequentCourses.putIfAbsent(
                normalized, new LinkedHashSet<>()) == null;
    }

    public boolean addPrerequisite(String prerequisite, String course) {
        String first = normalize(prerequisite);
        String second = normalize(course);

        if (first == null || second == null || first.equals(second)
                || !subsequentCourses.containsKey(first)
                || !subsequentCourses.containsKey(second)) {
            return false;
        }
        return subsequentCourses.get(first).add(second);
    }

    public boolean reachable(String from, String to) {
        String source = normalize(from);
        String target = normalize(to);

        if (source == null || target == null
                || !subsequentCourses.containsKey(source)
                || !subsequentCourses.containsKey(target)) {
            return false;
        }

        return reachableDfs(source, target, new LinkedHashSet<>());
    }

    private boolean reachableDfs(
            String current, String target, Set<String> visited) {
        if (current.equals(target)) {
            return true;
        }
        if (!visited.add(current)) {
            return false;
        }

        for (String next : subsequentCourses.get(current)) {
            if (reachableDfs(next, target, visited)) {
                return true;
            }
        }
        return false;
    }

    public List<String> affectedCourses(String course) {
        String start = normalize(course);
        if (start == null || !subsequentCourses.containsKey(start)) {
            return List.of();
        }

        Set<String> visited = new LinkedHashSet<>();
        collectAffected(start, start, visited);
        return List.copyOf(new ArrayList<>(visited));
    }

    private void collectAffected(
            String current, String original, Set<String> visited) {
        for (String next : subsequentCourses.get(current)) {
            if (!next.equals(original) && visited.add(next)) {
                collectAffected(next, original, visited);
            }
        }
    }

    private static String normalize(String course) {
        if (course == null || course.isBlank()) {
            return null;
        }
        return course.trim().toUpperCase();
    }

    public static void main(String[] args) {
        CoursePlanningGraph graph = new CoursePlanningGraph();

        for (String course : List.of("CS101", "CS201", "CS202", "CS301")) {
            graph.addCourse(course);
        }
        graph.addPrerequisite("CS101", "CS201");
        graph.addPrerequisite("CS101", "CS202");
        graph.addPrerequisite("CS201", "CS301");
        graph.addPrerequisite("CS202", "CS301");
        graph.addPrerequisite("CS301", "CS101");

        System.out.println("CS101 reaches CS301 = "
                + graph.reachable("CS101", "CS301"));
        System.out.println("CS202 reaches CS201 = "
                + graph.reachable("CS202", "CS201"));
        System.out.println("same existing course = "
                + graph.reachable("CS101", "CS101"));
        System.out.println("missing course = "
                + graph.reachable("CS101", "NONE"));
        System.out.println("affected by CS101 = "
                + graph.affectedCourses("CS101"));
        System.out.println("missing affected = "
                + graph.affectedCourses("NONE"));
    }
}

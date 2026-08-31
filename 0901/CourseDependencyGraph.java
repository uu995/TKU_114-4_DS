import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CourseDependencyGraph {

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

    public boolean addDependency(String prerequisite, String course) {
        String prerequisiteCode = normalize(prerequisite);
        String courseCode = normalize(course);

        if (prerequisiteCode == null || courseCode == null
                || prerequisiteCode.equals(courseCode)
                || !subsequentCourses.containsKey(prerequisiteCode)
                || !subsequentCourses.containsKey(courseCode)) {
            return false;
        }

        return subsequentCourses.get(prerequisiteCode).add(courseCode);
    }

    public List<String> prerequisitesOf(String course) {
        String courseCode = normalize(course);
        if (courseCode == null || !subsequentCourses.containsKey(courseCode)) {
            return List.of();
        }

        List<String> result = new ArrayList<>();
        for (Map.Entry<String, Set<String>> entry
                : subsequentCourses.entrySet()) {
            if (entry.getValue().contains(courseCode)) {
                result.add(entry.getKey());
            }
        }
        result.sort(String::compareTo);
        return result;
    }

    public List<String> subsequentOf(String course) {
        String courseCode = normalize(course);
        Set<String> result = courseCode == null
                ? null : subsequentCourses.get(courseCode);

        if (result == null) {
            return List.of();
        }

        List<String> sorted = new ArrayList<>(result);
        sorted.sort(String::compareTo);
        return sorted;
    }

    public int inDegree(String course) {
        return prerequisitesOf(course).size();
    }

    public int outDegree(String course) {
        return subsequentOf(course).size();
    }

    public void printReport() {
        for (String course : subsequentCourses.keySet()) {
            System.out.println(course
                    + " prerequisites=" + prerequisitesOf(course)
                    + " subsequent=" + subsequentOf(course)
                    + " in=" + inDegree(course)
                    + " out=" + outDegree(course));
        }
    }

    private static String normalize(String course) {
        if (course == null || course.isBlank()) {
            return null;
        }
        return course.trim().toUpperCase();
    }

    public static void main(String[] args) {
        CourseDependencyGraph graph = new CourseDependencyGraph();

        for (String course : List.of("CS101", "CS201", "CS202", "CS301")) {
            graph.addCourse(course);
        }

        graph.addDependency("CS101", "CS201");
        graph.addDependency("CS101", "CS202");
        graph.addDependency("CS201", "CS301");
        graph.addDependency("CS202", "CS301");

        System.out.println("duplicate dependency = "
                + graph.addDependency("CS101", "CS201"));
        System.out.println("missing course = "
                + graph.addDependency("CS101", "CS999"));
        graph.printReport();
    }
}

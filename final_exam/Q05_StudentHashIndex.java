import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

public class Q05_StudentHashIndex {

    private final Map<String, Set<String>> coursesByStudent =
            new LinkedHashMap<>();
    private final Map<String, Set<String>> studentsByCourse =
            new LinkedHashMap<>();
    private int enrollmentCount;

    public boolean enroll(String studentId, String courseId) {
        String student = normalize(studentId);
        String course = normalize(courseId);

        if (student == null || course == null) {
            return false;
        }

        Set<String> courses = coursesByStudent.computeIfAbsent(
                student, key -> new LinkedHashSet<>());
        if (!courses.add(course)) {
            return false;
        }

        studentsByCourse.computeIfAbsent(
                course, key -> new LinkedHashSet<>()).add(student);
        enrollmentCount++;
        return true;
    }

    public boolean drop(String studentId, String courseId) {
        String student = normalize(studentId);
        String course = normalize(courseId);

        if (student == null || course == null) {
            return false;
        }

        Set<String> courses = coursesByStudent.get(student);
        if (courses == null || !courses.remove(course)) {
            return false;
        }

        Set<String> students = studentsByCourse.get(course);
        if (students != null) {
            students.remove(student);
            if (students.isEmpty()) {
                studentsByCourse.remove(course);
            }
        }

        if (courses.isEmpty()) {
            coursesByStudent.remove(student);
        }

        enrollmentCount--;
        return true;
    }

    public Set<String> coursesOf(String studentId) {
        String student = normalize(studentId);
        Set<String> courses = student == null
                ? null : coursesByStudent.get(student);

        if (courses == null) {
            return Collections.emptySet();
        }
        return Collections.unmodifiableSet(new LinkedHashSet<>(courses));
    }

    public Set<String> studentsIn(String courseId) {
        String course = normalize(courseId);
        Set<String> students = course == null
                ? null : studentsByCourse.get(course);

        if (students == null) {
            return Collections.emptySet();
        }
        return Collections.unmodifiableSet(new LinkedHashSet<>(students));
    }

    public int enrollmentCount() {
        return enrollmentCount;
    }

    private static String normalize(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return value.trim().toUpperCase();
    }

    public static void main(String[] args) {
        Q05_StudentHashIndex index = new Q05_StudentHashIndex();

        System.out.println("enroll S01/DS = " + index.enroll(" S01 ", "ds"));
        System.out.println("enroll S01/JAVA = "
                + index.enroll("s01", "JAVA"));
        System.out.println("enroll S02/DS = " + index.enroll("S02", "DS"));
        System.out.println("duplicate = " + index.enroll("S01", "DS"));
        System.out.println("blank = " + index.enroll(" ", "DS"));
        System.out.println("S01 courses = " + index.coursesOf("S01"));
        System.out.println("DS students = " + index.studentsIn("DS"));
        System.out.println("count = " + index.enrollmentCount());
        System.out.println("drop S01/DS = " + index.drop("S01", "DS"));
        System.out.println("drop missing = " + index.drop("S01", "DS"));
        System.out.println("drop last S01 course = "
                + index.drop("S01", "JAVA"));
        System.out.println("S01 courses after drop = "
                + index.coursesOf("S01"));
        System.out.println("count = " + index.enrollmentCount());
    }
}

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

public class EnrollmentConflictSet {

    public record EnrollmentKey(String studentId, String courseCode) {

        public EnrollmentKey {
            studentId = normalize(studentId, "studentId");
            courseCode = normalize(courseCode, "courseCode");
        }

        private static String normalize(String value, String field) {
            if (value == null || value.isBlank()) {
                throw new IllegalArgumentException(field + " must not be blank");
            }
            return value.trim().toUpperCase();
        }
    }

    public static List<EnrollmentKey> findDuplicates(
            List<EnrollmentKey> enrollments) {
        Set<EnrollmentKey> accepted = new HashSet<>();
        Set<EnrollmentKey> reported = new HashSet<>();
        List<EnrollmentKey> duplicates = new ArrayList<>();

        if (enrollments != null) {
            for (EnrollmentKey enrollment : enrollments) {
                if (enrollment != null
                        && !accepted.add(enrollment)
                        && reported.add(enrollment)) {
                    duplicates.add(enrollment);
                }
            }
        }

        duplicates.sort((first, second) -> {
            int studentComparison = first.studentId()
                    .compareTo(second.studentId());
            return studentComparison != 0
                    ? studentComparison
                    : first.courseCode().compareTo(second.courseCode());
        });
        return duplicates;
    }

    public static Map<String, Set<String>> coursesByStudent(
            List<EnrollmentKey> enrollments) {
        Map<String, Set<String>> result = new TreeMap<>();

        if (enrollments != null) {
            for (EnrollmentKey enrollment : enrollments) {
                if (enrollment != null) {
                    result.computeIfAbsent(
                            enrollment.studentId(), key -> new TreeSet<>())
                            .add(enrollment.courseCode());
                }
            }
        }
        return result;
    }

    public static Map<String, Integer> studentCountByCourse(
            List<EnrollmentKey> enrollments) {
        Map<String, Set<String>> studentsByCourse = new TreeMap<>();

        if (enrollments != null) {
            for (EnrollmentKey enrollment : enrollments) {
                if (enrollment != null) {
                    studentsByCourse.computeIfAbsent(
                            enrollment.courseCode(), key -> new HashSet<>())
                            .add(enrollment.studentId());
                }
            }
        }

        Map<String, Integer> result = new TreeMap<>();
        for (Map.Entry<String, Set<String>> entry
                : studentsByCourse.entrySet()) {
            result.put(entry.getKey(), entry.getValue().size());
        }
        return result;
    }

    public static void main(String[] args) {
        List<EnrollmentKey> enrollments = new ArrayList<>();
        enrollments.add(new EnrollmentKey("S01", "DS"));
        enrollments.add(new EnrollmentKey("S01", "JAVA"));
        enrollments.add(new EnrollmentKey("s01", "ds"));
        enrollments.add(new EnrollmentKey("S02", "DS"));
        enrollments.add(new EnrollmentKey("S02", "DS"));
        enrollments.add(new EnrollmentKey("S03", "GRAPH"));
        enrollments.add(null);

        System.out.println("duplicates = " + findDuplicates(enrollments));
        System.out.println("courses by student = "
                + coursesByStudent(enrollments));
        System.out.println("students by course = "
                + studentCountByCourse(enrollments));
        System.out.println("empty duplicates = "
                + findDuplicates(List.of()));
    }
}

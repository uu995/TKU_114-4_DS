import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class EnrollmentSetSystem {
    static class Enrollment {
        private final String studentId, courseCode;
        Enrollment(String studentId, String courseCode) { this.studentId = studentId; this.courseCode = courseCode; }
        @Override public boolean equals(Object other) {
            if (this == other) return true;
            if (!(other instanceof Enrollment enrollment)) return false;
            return Objects.equals(studentId, enrollment.studentId) && Objects.equals(courseCode, enrollment.courseCode);
        }
        @Override public int hashCode() { return Objects.hash(studentId, courseCode); }
        @Override public String toString() { return studentId + "-" + courseCode; }
    }

    public static void main(String[] args) {
        Set<Enrollment> enrollments = new HashSet<>();
        System.out.println("新增 S101 Java=" + enrollments.add(new Enrollment("S101", "Java")));
        System.out.println("新增 S101 Tree=" + enrollments.add(new Enrollment("S101", "Tree")));
        System.out.println("重複新增 S101 Java=" + enrollments.add(new Enrollment("S101", "Java")));
        Enrollment sameIdentity = new Enrollment("S101", "Java");
        System.out.println("contains=" + enrollments.contains(sameIdentity));
        System.out.println("取消=" + enrollments.remove(sameIdentity));
        System.out.println("目前=" + enrollments);
    }
}

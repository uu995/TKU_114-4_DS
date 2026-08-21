import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CourseCollectionManager {
    static class CourseEnrollment {
        private final String studentId, name;
        private int score;
        private final Set<String> tags = new HashSet<>();
        CourseEnrollment(String studentId, String name, int score) {
            this.studentId = studentId; this.name = name; this.score = validScore(score);
        }
        String getStudentId() { return studentId; }
        int getScore() { return score; }
        void setScore(int score) { this.score = validScore(score); }
        void addTag(String tag) { if (tag != null && !tag.isBlank()) tags.add(tag.trim().toLowerCase()); }
        boolean hasTag(String tag) { return tag != null && tags.contains(tag.trim().toLowerCase()); }
        static int validScore(int score) { return Math.max(0, Math.min(100, score)); }
        @Override public String toString() { return studentId + " " + name + "=" + score + " " + tags; }
    }

    static class Manager {
        private final List<CourseEnrollment> order = new ArrayList<>();
        private final Set<String> ids = new HashSet<>();
        private final Map<String, CourseEnrollment> byId = new HashMap<>();
        boolean enroll(CourseEnrollment enrollment) {
            if (enrollment == null || !ids.add(enrollment.getStudentId())) return false;
            order.add(enrollment); byId.put(enrollment.getStudentId(), enrollment); return true;
        }
        boolean updateScore(String studentId, int score) {
            CourseEnrollment enrollment = byId.get(studentId);
            if (enrollment == null) return false;
            enrollment.setScore(score); return true;
        }
        List<CourseEnrollment> findByTag(String tag) {
            List<CourseEnrollment> result = new ArrayList<>();
            for (CourseEnrollment enrollment : order) if (enrollment.hasTag(tag)) result.add(enrollment);
            return result;
        }
        Map<String, Integer> scoreDistribution() {
            Map<String, Integer> result = new HashMap<>();
            for (String grade : List.of("A", "B", "C", "D", "F")) result.put(grade, 0);
            for (CourseEnrollment enrollment : order) {
                int score = enrollment.getScore();
                String grade = score >= 90 ? "A" : score >= 80 ? "B" : score >= 70 ? "C" : score >= 60 ? "D" : "F";
                result.put(grade, result.get(grade) + 1);
            }
            return result;
        }
        List<CourseEnrollment> top(int count) {
            List<CourseEnrollment> ranking = new ArrayList<>(order);
            ranking.sort(Comparator.comparingInt(CourseEnrollment::getScore).reversed().thenComparing(CourseEnrollment::getStudentId));
            return new ArrayList<>(ranking.subList(0, Math.max(0, Math.min(count, ranking.size()))));
        }
        void removeBelow(int minimum) {
            order.removeIf(enrollment -> enrollment.getScore() < minimum);
            ids.clear(); byId.clear();
            for (CourseEnrollment enrollment : order) { ids.add(enrollment.getStudentId()); byId.put(enrollment.getStudentId(), enrollment); }
        }
        List<CourseEnrollment> all() { return new ArrayList<>(order); }
    }

    public static void main(String[] args) {
        Manager manager = new Manager();
        CourseEnrollment amy = new CourseEnrollment("S101", "Amy", 88); amy.addTag("Java"); amy.addTag(" ");
        CourseEnrollment ben = new CourseEnrollment("S102", "Ben", 55); ben.addTag("Tree");
        CourseEnrollment cara = new CourseEnrollment("S103", "Cara", 92); cara.addTag("Java");
        manager.enroll(amy); manager.enroll(ben); manager.enroll(cara);
        manager.enroll(new CourseEnrollment("S104", "Dan", 75)); manager.enroll(new CourseEnrollment("S105", "Eva", 92)); manager.enroll(new CourseEnrollment("S106", "Finn", 65));
        System.out.println("重複學號=" + manager.enroll(new CourseEnrollment("S101", "Amy2", 100)));
        System.out.println("更新=" + manager.updateScore("S106", 85));
        System.out.println("Java=" + manager.findByTag("java"));
        System.out.println("分布=" + manager.scoreDistribution());
        System.out.println("前三=" + manager.top(3));
        manager.removeBelow(60);
        System.out.println("清理後=" + manager.all());
    }
}

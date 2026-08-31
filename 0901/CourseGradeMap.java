import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CourseGradeMap {

    private final Map<String, List<Integer>> gradesByCourse = new HashMap<>();

    public boolean addGrade(String courseCode, int grade) {
        if (courseCode == null || courseCode.isBlank()
                || grade < 0 || grade > 100) {
            return false;
        }

        String normalizedCode = courseCode.trim().toUpperCase();
        gradesByCourse
                .computeIfAbsent(normalizedCode, key -> new ArrayList<>())
                .add(grade);
        return true;
    }

    public double average(String courseCode) {
        List<Integer> grades = findGrades(courseCode);
        if (grades == null || grades.isEmpty()) {
            return 0.0;
        }

        long total = 0;
        for (int grade : grades) {
            total += grade;
        }
        return (double) total / grades.size();
    }

    public Integer highest(String courseCode) {
        List<Integer> grades = findGrades(courseCode);
        if (grades == null || grades.isEmpty()) {
            return null;
        }

        int highest = grades.get(0);
        for (int grade : grades) {
            highest = Math.max(highest, grade);
        }
        return highest;
    }

    public List<String> sortedReport() {
        List<String> courseCodes = new ArrayList<>(gradesByCourse.keySet());
        courseCodes.sort(String::compareTo);

        List<String> report = new ArrayList<>();
        for (String courseCode : courseCodes) {
            report.add(String.format(
                    "%s count=%d average=%.2f highest=%d",
                    courseCode,
                    gradesByCourse.get(courseCode).size(),
                    average(courseCode),
                    highest(courseCode)));
        }
        return report;
    }

    private List<Integer> findGrades(String courseCode) {
        if (courseCode == null || courseCode.isBlank()) {
            return null;
        }
        return gradesByCourse.get(courseCode.trim().toUpperCase());
    }

    public static void main(String[] args) {
        CourseGradeMap gradeMap = new CourseGradeMap();

        gradeMap.addGrade("DS", 80);
        gradeMap.addGrade("ds", 90);
        gradeMap.addGrade("JAVA", 75);
        gradeMap.addGrade("JAVA", 100);

        System.out.println("invalid grade = "
                + gradeMap.addGrade("JAVA", 101));
        System.out.printf("DS average = %.2f%n", gradeMap.average("DS"));
        System.out.println("JAVA highest = " + gradeMap.highest("JAVA"));
        System.out.println("missing highest = " + gradeMap.highest("NONE"));

        for (String line : gradeMap.sortedReport()) {
            System.out.println(line);
        }
    }
}

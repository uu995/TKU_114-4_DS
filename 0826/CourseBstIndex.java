import java.util.ArrayList;
import java.util.List;

public class CourseBstIndex {

    public static class Course {
        private final String courseCode;
        private final String courseName;
        private int credit;

        public Course(String courseCode, String courseName, int credit) {
            if (courseCode == null || courseCode.isBlank()) {
                throw new IllegalArgumentException("courseCode 不可為空白");
            }

            this.courseCode = courseCode.trim();
            this.courseName = courseName == null ? "" : courseName.trim();
            this.credit = normalizeCredit(credit);
        }

        private static int normalizeCredit(int credit) {
            return Math.max(1, Math.min(6, credit));
        }

        public String getCourseCode() {
            return courseCode;
        }

        public int getCredit() {
            return credit;
        }

        private void setCredit(int credit) {
            this.credit = normalizeCredit(credit);
        }

        @Override
        public String toString() {
            return courseCode + " " + courseName + " (" + credit + ")";
        }
    }

    private static class Node {
        Course course;
        Node left;
        Node right;

        Node(Course course) {
            this.course = course;
        }
    }

    private Node root;

    public boolean add(Course course) {
        if (course == null) {
            return false;
        }
        if (root == null) {
            root = new Node(course);
            return true;
        }

        Node current = root;
        while (true) {
            int comparison = course.getCourseCode()
                    .compareTo(current.course.getCourseCode());

            if (comparison == 0) {
                return false;
            }
            if (comparison < 0) {
                if (current.left == null) {
                    current.left = new Node(course);
                    return true;
                }
                current = current.left;
            } else {
                if (current.right == null) {
                    current.right = new Node(course);
                    return true;
                }
                current = current.right;
            }
        }
    }

    public Course find(String courseCode) {
        Node node = findNode(courseCode);
        return node == null ? null : node.course;
    }

    private Node findNode(String courseCode) {
        if (courseCode == null || courseCode.isBlank()) {
            return null;
        }

        Node current = root;
        while (current != null) {
            int comparison = courseCode.trim()
                    .compareTo(current.course.getCourseCode());
            if (comparison == 0) {
                return current;
            }
            current = comparison < 0 ? current.left : current.right;
        }
        return null;
    }

    public boolean updateCredit(String courseCode, int credit) {
        Node node = findNode(courseCode);
        if (node == null) {
            return false;
        }

        node.course.setCredit(credit);
        return true;
    }

    public boolean remove(String courseCode) {
        if (findNode(courseCode) == null) {
            return false;
        }

        root = remove(root, courseCode.trim());
        return true;
    }

    private Node remove(Node node, String courseCode) {
        int comparison = courseCode.compareTo(node.course.getCourseCode());

        if (comparison < 0) {
            node.left = remove(node.left, courseCode);
        } else if (comparison > 0) {
            node.right = remove(node.right, courseCode);
        } else if (node.left == null) {
            return node.right;
        } else if (node.right == null) {
            return node.left;
        } else {
            Node successor = minimum(node.right);
            node.course = successor.course;
            node.right = remove(node.right, successor.course.getCourseCode());
        }

        return node;
    }

    private Node minimum(Node node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }

    public List<Course> range(String low, String high) {
        List<Course> courses = new ArrayList<>();

        if (low != null && high != null && low.compareTo(high) <= 0) {
            collectRange(root, low, high, courses);
        }
        return courses;
    }

    private void collectRange(Node node, String low, String high,
            List<Course> courses) {
        if (node == null) {
            return;
        }

        String code = node.course.getCourseCode();
        if (low.compareTo(code) < 0) {
            collectRange(node.left, low, high, courses);
        }
        if (low.compareTo(code) <= 0 && code.compareTo(high) <= 0) {
            courses.add(node.course);
        }
        if (code.compareTo(high) < 0) {
            collectRange(node.right, low, high, courses);
        }
    }

    public List<Course> sortedReport() {
        List<Course> courses = new ArrayList<>();
        inorder(root, courses);
        return courses;
    }

    private void inorder(Node node, List<Course> courses) {
        if (node == null) {
            return;
        }
        inorder(node.left, courses);
        courses.add(node.course);
        inorder(node.right, courses);
    }

    public static void main(String[] args) {
        CourseBstIndex index = new CourseBstIndex();

        index.add(new Course("CS201", "Data Structures", 3));
        index.add(new Course("CS101", "Programming", 0));
        index.add(new Course("CS301", "Algorithms", 8));
        index.add(new Course("CS250", "Database", 3));

        System.out.println("duplicate = "
                + index.add(new Course("CS201", "Duplicate", 3)));
        System.out.println("find CS250 = " + index.find("CS250"));
        System.out.println("find null = " + index.find(null));
        System.out.println("update CS101 = "
                + index.updateCredit("CS101", 4));
        System.out.println("range CS150..CS300 = "
                + index.range("CS150", "CS300"));
        System.out.println("invalid range = "
                + index.range("CS300", "CS100"));
        System.out.println("remove root = " + index.remove("CS201"));
        System.out.println("remove missing = " + index.remove("CS999"));
        System.out.println("sorted report = " + index.sortedReport());
    }
}

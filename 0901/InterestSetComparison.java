import java.util.Set;
import java.util.TreeSet;

public class InterestSetComparison {

    public static Set<String> union(Set<String> first, Set<String> second) {
        Set<String> result = copyValid(first);
        result.addAll(copyValid(second));
        return result;
    }

    public static Set<String> intersection(
            Set<String> first, Set<String> second) {
        Set<String> result = copyValid(first);
        result.retainAll(copyValid(second));
        return result;
    }

    public static Set<String> firstOnly(
            Set<String> first, Set<String> second) {
        Set<String> result = copyValid(first);
        result.removeAll(copyValid(second));
        return result;
    }

    public static Set<String> secondOnly(
            Set<String> first, Set<String> second) {
        Set<String> result = copyValid(second);
        result.removeAll(copyValid(first));
        return result;
    }

    private static Set<String> copyValid(Set<String> source) {
        Set<String> result = new TreeSet<>();

        if (source != null) {
            for (String value : source) {
                if (value != null && !value.isBlank()) {
                    result.add(value.trim().toLowerCase());
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Set<String> first = Set.of("Java", "Music", "Hiking");
        Set<String> second = Set.of("music", "Travel", "Java");

        System.out.println("union = " + union(first, second));
        System.out.println("intersection = " + intersection(first, second));
        System.out.println("first only = " + firstOnly(first, second));
        System.out.println("second only = " + secondOnly(first, second));
        System.out.println("first unchanged = " + first);
        System.out.println("second unchanged = " + second);
        System.out.println("null union = " + union(null, second));
    }
}

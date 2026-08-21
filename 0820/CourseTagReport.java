import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CourseTagReport {
    public static void main(String[] args) {
        String[] input = {"Java", "Tree", "Java", "Graph", "Tree", "Java"};
        List<String> originalOrder = new ArrayList<>();
        Set<String> uniqueTags = new HashSet<>();
        Map<String, Integer> counts = new HashMap<>();

        for (String tag : input) {
            originalOrder.add(tag);
            uniqueTags.add(tag);
            counts.put(tag, counts.getOrDefault(tag, 0) + 1);
        }
        System.out.println("原始順序 List=" + originalOrder);
        System.out.println("不重複標籤 Set=" + uniqueTags);
        System.out.println("出現次數 Map=" + counts);
        System.out.println("List 保留順序與重複；Set 判斷不同標籤；Map 查詢每個標籤次數。");
    }
}

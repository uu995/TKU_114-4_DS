import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class WordIndexSystem {
    public static void main(String[] args) {
        String[] sentences = {"Java is fun, Java is useful.", "Collections make Java useful.", "Fun code uses collections."};
        Map<String, Integer> counts = new HashMap<>();
        Set<String> uniqueWords = new HashSet<>();
        for (String sentence : sentences) {
            for (String word : sentence.toLowerCase().replaceAll("[.,]", "").split("\\s+")) {
                if (!word.isBlank()) {
                    uniqueWords.add(word);
                    counts.put(word, counts.getOrDefault(word, 0) + 1);
                }
            }
        }
        System.out.println("不重複單字=" + uniqueWords);
        System.out.println("單字次數=" + counts);
        System.out.println("至少出現兩次：");
        for (Map.Entry<String, Integer> entry : counts.entrySet())
            if (entry.getValue() >= 2) System.out.println(entry.getKey() + "=" + entry.getValue());
    }
}

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class Q07_RequestPipeline {
    public static boolean isBalanced(String text) {
        if (text == null) return false;
        Deque<Character> stack = new ArrayDeque<>();
        for (char symbol : text.toCharArray()) {
            if (symbol == '(' || symbol == '[' || symbol == '{') {
                stack.push(symbol);
            } else if (symbol == ')' || symbol == ']' || symbol == '}') {
                if (stack.isEmpty()) return false;
                char open = stack.pop();
                if ((symbol == ')' && open != '(')
                        || (symbol == ']' && open != '[')
                        || (symbol == '}' && open != '{')) return false;
            }
        }
        return stack.isEmpty();
    }

    public static List<String> process(String[] commands) {
        List<String> results = new ArrayList<>();
        if (commands == null) return results;
        Deque<String> urgent = new ArrayDeque<>();
        Deque<String> normal = new ArrayDeque<>();
        for (String command : commands) {
            if (command == null || command.isBlank()) continue;
            String[] parts = command.trim().split("\\s+");
            if (parts.length == 2 && parts[0].equals("NORMAL")) normal.offerLast(parts[1]);
            else if (parts.length == 2 && parts[0].equals("URGENT")) urgent.offerLast(parts[1]);
            else if (parts.length == 1 && parts[0].equals("PROCESS")) {
                String request = urgent.isEmpty() ? normal.pollFirst() : urgent.pollFirst();
                results.add(request == null ? "EMPTY" : request);
            }
        }
        return results;
    }
}

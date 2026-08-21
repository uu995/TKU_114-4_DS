import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionChoiceReport {
    public static void main(String[] args){
        List<String> history=new ArrayList<>();history.add("java");history.add("java");
        Set<String> members=new HashSet<>();members.add("M1");members.add("M1");
        Map<String,Integer> scores=new HashMap<>();scores.put("S1",90);
        Deque<String> printQueue=new ArrayDeque<>();printQueue.offerLast("job1");printQueue.offerLast("job2");
        Deque<String> undo=new ArrayDeque<>();undo.push("delete");undo.push("type");
        System.out.println("搜尋紀錄：List / ArrayList = "+history);System.out.println("會員編號：Set / HashSet = "+members);
        System.out.println("學號成績：Map / HashMap = "+scores.get("S1"));System.out.println("列印工作：Deque / ArrayDeque = "+printQueue.pollFirst());System.out.println("復原操作：Deque / ArrayDeque = "+undo.pop());
    }
}

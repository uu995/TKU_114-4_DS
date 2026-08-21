import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ListImplementationLab {
    static int operate(List<Integer> values) {
        values.add(10); values.add(30); values.add(40); values.add(1, 20);
        System.out.println(values + ", search 30=" + values.indexOf(30));
        values.remove(Integer.valueOf(20));
        int sum = 0; for (int value : values) sum += value;
        System.out.println("after remove=" + values + ", sum=" + sum);
        return sum;
    }
    public static void main(String[] args) {
        System.out.println("ArrayList sum=" + operate(new ArrayList<>()));
        System.out.println("LinkedList sum=" + operate(new LinkedList<>()));
        System.out.println("ArrayList 通常適合 index 存取；LinkedList 在已定位節點時較適合插入/刪除。");
    }
}

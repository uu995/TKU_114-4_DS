import java.util.Objects;

public class GenericArrayTools {
    static <T> int countMatches(T[] data, T target) {
        if (data == null) return 0;
        int count = 0;
        for (T value : data) if (Objects.equals(value, target)) count++;
        return count;
    }

    static <T> T last(T[] data) {
        return data == null || data.length == 0 ? null : data[data.length - 1];
    }

    static <T> void swap(T[] data, int first, int second) {
        if (data == null || first < 0 || second < 0
                || first >= data.length || second >= data.length) return;
        T temporary = data[first];
        data[first] = data[second];
        data[second] = temporary;
    }

    public static void main(String[] args) {
        String[] names = {"Amy", "Ben", "Amy"};
        Integer[] scores = {80, 90, 80};
        System.out.println("Amy 次數=" + countMatches(names, "Amy"));
        System.out.println("80 次數=" + countMatches(scores, 80));
        System.out.println("最後名字=" + last(names));
        System.out.println("空陣列=" + last(new String[0]));
        swap(names, 0, 1);
        swap(scores, 0, 99); // 不合法 index，保持原狀
        System.out.println(java.util.Arrays.toString(names));
    }
}

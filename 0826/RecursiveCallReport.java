import java.util.Arrays;

public class RecursiveCallReport {

    public static int sum(int[] data, int index) {
        if (data == null || index >= data.length) {
            System.out.printf("index=%d, base case, return=0%n", index);
            return 0;
        }

        int recursiveResult = sum(data, index + 1);
        int result = data[index] + recursiveResult;

        System.out.printf(
                "index=%d, current=%d, recursiveResult=%d, return=%d%n",
                index, data[index], recursiveResult, result);
        return result;
    }

    private static void runCase(int[] data) {
        System.out.println("data = " + Arrays.toString(data));
        System.out.println("sum = " + sum(data, 0));
        System.out.println();
    }

    public static void main(String[] args) {
        runCase(new int[] { 4, 7, 2, 9 });
        runCase(new int[] { 5 });
        runCase(new int[0]);
    }
}

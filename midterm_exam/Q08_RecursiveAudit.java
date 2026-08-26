public class Q08_RecursiveAudit {
    public static int sumValid(int[] data, int index) {
        if (data == null || index < 0 || index >= data.length) return 0;
        int current = data[index] >= 0 && data[index] <= 100 ? data[index] : 0;
        return current + sumValid(data, index + 1);
    }

    public static int countOccurrences(int[] data, int index, int target) {
        if (data == null || index < 0 || index >= data.length) return 0;
        return (data[index] == target ? 1 : 0) + countOccurrences(data, index + 1, target);
    }

    public static boolean isPalindrome(String text, int left, int right) {
        if (text == null) return false;
        if (left >= right) return true;
        if (left < 0 || right >= text.length()) return false;
        if (!Character.isLetterOrDigit(text.charAt(left))) return isPalindrome(text, left + 1, right);
        if (!Character.isLetterOrDigit(text.charAt(right))) return isPalindrome(text, left, right - 1);
        return Character.toLowerCase(text.charAt(left)) == Character.toLowerCase(text.charAt(right))
                && isPalindrome(text, left + 1, right - 1);
    }
}

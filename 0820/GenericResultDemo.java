public class GenericResultDemo {
    static class Result<T> {
        private final boolean success;
        private final String message;
        private final T data;

        Result(boolean success, String message, T data) {
            this.success = success;
            this.message = message == null ? "" : message;
            this.data = data;
        }

        boolean isSuccess() { return success; }
        String getMessage() { return message; }
        T getData() { return data; }
    }

    public static void main(String[] args) {
        Result<String> text = new Result<>(true, "讀取成功", "Java");
        Result<Integer> number = new Result<>(true, "分數讀取成功", 95);
        Result<String> failed = new Result<>(false, "找不到資料", null);

        System.out.println(text.getData().toUpperCase());
        System.out.println(number.getData() + 5);
        System.out.println(failed.getMessage() + "，data=" + failed.getData());
    }
}

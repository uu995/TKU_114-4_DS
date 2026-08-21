import java.util.ArrayDeque;
import java.util.Deque;

public class BrowserBackStack {
    static class Browser {
        private final Deque<String> history = new ArrayDeque<>();
        void visit(String page) { if (page != null && !page.isBlank()) history.push(page); }
        String back() { return history.pollFirst() == null ? "EMPTY" : history.peekFirst() == null ? "HOME" : history.peekFirst(); }
        String current() { return history.peekFirst() == null ? "HOME" : history.peekFirst(); }
    }
    public static void main(String[] args) {
        Browser browser = new Browser();
        browser.visit("Home"); browser.visit("Search"); browser.visit("Product");
        System.out.println("current=" + browser.current());
        System.out.println("back=" + browser.back());
        browser.visit("Cart"); System.out.println("current=" + browser.current());
        System.out.println("back=" + browser.back());
        System.out.println("back=" + browser.back());
        System.out.println("back=" + browser.back());
    }
}

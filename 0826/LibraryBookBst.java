import java.util.ArrayList;
import java.util.List;

public class LibraryBookBst {

    public static class Book {
        private final String isbn;
        private final String title;
        private final String author;
        private boolean available;

        public Book(String isbn, String title, String author) {
            if (isbn == null || isbn.isBlank()) {
                throw new IllegalArgumentException("isbn 不可為空白");
            }

            this.isbn = isbn.trim();
            this.title = title == null ? "" : title.trim();
            this.author = author == null ? "" : author.trim();
            this.available = true;
        }

        public String getIsbn() {
            return isbn;
        }

        public boolean isAvailable() {
            return available;
        }

        @Override
        public String toString() {
            return isbn + " " + title + " / " + author
                    + " [" + (available ? "available" : "borrowed") + "]";
        }
    }

    private static class Node {
        Book book;
        Node left;
        Node right;

        Node(Book book) {
            this.book = book;
        }
    }

    private Node root;

    public boolean add(Book book) {
        if (book == null) {
            return false;
        }
        if (root == null) {
            root = new Node(book);
            return true;
        }

        Node current = root;
        while (true) {
            int comparison = book.getIsbn().compareTo(current.book.getIsbn());
            if (comparison == 0) {
                return false;
            }
            if (comparison < 0) {
                if (current.left == null) {
                    current.left = new Node(book);
                    return true;
                }
                current = current.left;
            } else {
                if (current.right == null) {
                    current.right = new Node(book);
                    return true;
                }
                current = current.right;
            }
        }
    }

    public Book find(String isbn) {
        Node node = findNode(isbn);
        return node == null ? null : node.book;
    }

    private Node findNode(String isbn) {
        if (isbn == null || isbn.isBlank()) {
            return null;
        }

        Node current = root;
        String key = isbn.trim();
        while (current != null) {
            int comparison = key.compareTo(current.book.getIsbn());
            if (comparison == 0) {
                return current;
            }
            current = comparison < 0 ? current.left : current.right;
        }
        return null;
    }

    public boolean borrow(String isbn) {
        Node node = findNode(isbn);
        if (node == null || !node.book.available) {
            return false;
        }

        node.book.available = false;
        return true;
    }

    public boolean returnBook(String isbn) {
        Node node = findNode(isbn);
        if (node == null || node.book.available) {
            return false;
        }

        node.book.available = true;
        return true;
    }

    public boolean remove(String isbn) {
        Node node = findNode(isbn);
        if (node == null || !node.book.available) {
            return false;
        }

        root = remove(root, isbn.trim());
        return true;
    }

    private Node remove(Node node, String isbn) {
        int comparison = isbn.compareTo(node.book.getIsbn());
        if (comparison < 0) {
            node.left = remove(node.left, isbn);
        } else if (comparison > 0) {
            node.right = remove(node.right, isbn);
        } else if (node.left == null) {
            return node.right;
        } else if (node.right == null) {
            return node.left;
        } else {
            Node successor = minimum(node.right);
            node.book = successor.book;
            node.right = remove(node.right, successor.book.getIsbn());
        }
        return node;
    }

    private Node minimum(Node node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }

    public List<Book> range(String low, String high) {
        List<Book> books = new ArrayList<>();
        if (low != null && high != null && low.compareTo(high) <= 0) {
            range(root, low, high, books);
        }
        return books;
    }

    private void range(Node node, String low, String high, List<Book> books) {
        if (node == null) {
            return;
        }

        String isbn = node.book.getIsbn();
        if (low.compareTo(isbn) < 0) {
            range(node.left, low, high, books);
        }
        if (low.compareTo(isbn) <= 0 && isbn.compareTo(high) <= 0) {
            books.add(node.book);
        }
        if (isbn.compareTo(high) < 0) {
            range(node.right, low, high, books);
        }
    }

    public List<Book> inorder() {
        List<Book> books = new ArrayList<>();
        inorder(root, books);
        return books;
    }

    private void inorder(Node node, List<Book> books) {
        if (node == null) {
            return;
        }
        inorder(node.left, books);
        books.add(node.book);
        inorder(node.right, books);
    }

    public static void main(String[] args) {
        LibraryBookBst library = new LibraryBookBst();

        library.add(new Book("978-003", "Trees", "Amy"));
        library.add(new Book("978-001", "Java", "Ben"));
        library.add(new Book("978-005", "Algorithms", "Cara"));
        library.add(new Book("978-004", "Testing", "Dan"));

        System.out.println("duplicate = "
                + library.add(new Book("978-003", "Other", "Nobody")));
        System.out.println("find null = " + library.find(null));
        System.out.println("borrow 978-003 = " + library.borrow("978-003"));
        System.out.println("borrow again = " + library.borrow("978-003"));
        System.out.println("remove borrowed = " + library.remove("978-003"));
        System.out.println("return book = " + library.returnBook("978-003"));
        System.out.println("remove returned = " + library.remove("978-003"));
        System.out.println("remove missing = " + library.remove("missing"));
        System.out.println("range = " + library.range("978-001", "978-004"));
        System.out.println("inorder = " + library.inorder());
    }
}

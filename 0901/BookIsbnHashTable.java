import java.util.ArrayList;
import java.util.List;

public class BookIsbnHashTable {

    public record Book(String isbn, String title, String author) {

        public Book {
            isbn = requireText(isbn, "isbn");
            title = requireText(title, "title");
            author = requireText(author, "author");
        }

        private static String requireText(String value, String field) {
            if (value == null || value.isBlank()) {
                throw new IllegalArgumentException(field + " must not be blank");
            }
            return value.trim();
        }
    }

    private static class Entry {
        Book book;

        Entry(Book book) {
            this.book = book;
        }

        @Override
        public String toString() {
            return book.toString();
        }
    }

    private final List<List<Entry>> buckets;
    private int size;

    public BookIsbnHashTable(int bucketCount) {
        if (bucketCount <= 0) {
            throw new IllegalArgumentException("bucketCount must be positive");
        }

        buckets = new ArrayList<>();
        for (int index = 0; index < bucketCount; index++) {
            buckets.add(new ArrayList<>());
        }
    }

    public boolean add(Book book) {
        if (book == null || findEntry(book.isbn()) != null) {
            return false;
        }

        buckets.get(index(book.isbn())).add(new Entry(book));
        size++;
        return true;
    }

    public boolean update(String isbn, String title, String author) {
        Entry entry = findEntry(isbn);
        if (entry == null) {
            return false;
        }

        entry.book = new Book(normalizeIsbn(isbn), title, author);
        return true;
    }

    public Book search(String isbn) {
        Entry entry = findEntry(isbn);
        return entry == null ? null : entry.book;
    }

    public boolean delete(String isbn) {
        String normalized = normalizeIsbn(isbn);
        if (normalized == null) {
            return false;
        }

        List<Entry> chain = buckets.get(index(normalized));
        for (int position = 0; position < chain.size(); position++) {
            if (chain.get(position).book.isbn().equals(normalized)) {
                chain.remove(position);
                size--;
                return true;
            }
        }
        return false;
    }

    public int size() {
        return size;
    }

    public double loadFactor() {
        return (double) size / buckets.size();
    }

    public String bucketReport() {
        StringBuilder report = new StringBuilder();

        for (int index = 0; index < buckets.size(); index++) {
            if (index > 0) {
                report.append(System.lineSeparator());
            }
            report.append(index).append(" -> ").append(buckets.get(index));
        }
        return report.toString();
    }

    private Entry findEntry(String isbn) {
        String normalized = normalizeIsbn(isbn);
        if (normalized == null) {
            return null;
        }

        for (Entry entry : buckets.get(index(normalized))) {
            if (entry.book.isbn().equals(normalized)) {
                return entry;
            }
        }
        return null;
    }

    private int index(String isbn) {
        return Math.floorMod(isbn.hashCode(), buckets.size());
    }

    private static String normalizeIsbn(String isbn) {
        if (isbn == null || isbn.isBlank()) {
            return null;
        }
        return isbn.trim();
    }

    public static void main(String[] args) {
        BookIsbnHashTable table = new BookIsbnHashTable(3);

        table.add(new Book("978-001", "Java", "Amy"));
        table.add(new Book("978-002", "Graphs", "Ben"));
        table.add(new Book("978-003", "Hash Tables", "Cara"));

        System.out.println("duplicate = "
                + table.add(new Book("978-001", "Other", "Nobody")));
        System.out.println("update = "
                + table.update("978-001", "Modern Java", "Amy"));
        System.out.println("search = " + table.search("978-001"));
        System.out.println("missing = " + table.search("missing"));
        System.out.println("delete = " + table.delete("978-002"));
        System.out.println("delete missing = " + table.delete("978-002"));
        System.out.println("size = " + table.size());
        System.out.printf("load factor = %.2f%n", table.loadFactor());
        System.out.println(table.bucketReport());
    }
}

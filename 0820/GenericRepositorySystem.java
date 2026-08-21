import java.util.ArrayList;
import java.util.List;

public class GenericRepositorySystem {
    static class Repository<T> {
        private final List<T> items = new ArrayList<>();
        void add(T item) { items.add(item); }
        T get(int index) { return index < 0 || index >= items.size() ? null : items.get(index); }
        boolean remove(T item) { return items.remove(item); }
        int size() { return items.size(); }
        List<T> all() { return new ArrayList<>(items); }
    }

    static class Product {
        private final String id, name;
        Product(String id, String name) { this.id = id; this.name = name; }
        @Override public String toString() { return id + " " + name; }
    }

    public static void main(String[] args) {
        Repository<String> names = new Repository<>();
        names.add("Amy"); names.add("Ben");
        Repository<Product> products = new Repository<>();
        Product book = new Product("P01", "Java Book");
        products.add(book); products.add(new Product("P02", "Notebook"));
        System.out.println("names=" + names.all() + ", first=" + names.get(0));
        System.out.println("products=" + products.all() + ", size=" + products.size());
        System.out.println("removed=" + products.remove(book) + ", products=" + products.all());
    }
}

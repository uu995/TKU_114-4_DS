import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Q11_BstHashDirectory {

    private static class Node {
        int id;
        Node left;
        Node right;

        Node(int id) {
            this.id = id;
        }
    }

    private Node root;
    private final Map<Integer, String> namesById = new HashMap<>();

    public boolean add(int id, String name) {
        String normalizedName = normalizeName(name);
        if (id <= 0 || normalizedName == null || namesById.containsKey(id)) {
            return false;
        }

        root = addNode(root, id);
        namesById.put(id, normalizedName);
        return true;
    }

    public String findName(int id) {
        return namesById.get(id);
    }

    public boolean remove(int id) {
        if (!namesById.containsKey(id)) {
            return false;
        }

        root = removeNode(root, id);
        namesById.remove(id);
        return true;
    }

    public List<Integer> idsBetween(int low, int high) {
        if (low > high) {
            return List.of();
        }

        List<Integer> result = new ArrayList<>();
        collectRange(root, low, high, result);
        return List.copyOf(result);
    }

    public int size() {
        return namesById.size();
    }

    private Node addNode(Node node, int id) {
        if (node == null) {
            return new Node(id);
        }

        if (id < node.id) {
            node.left = addNode(node.left, id);
        } else {
            node.right = addNode(node.right, id);
        }
        return node;
    }

    private Node removeNode(Node node, int id) {
        if (node == null) {
            return null;
        }

        if (id < node.id) {
            node.left = removeNode(node.left, id);
        } else if (id > node.id) {
            node.right = removeNode(node.right, id);
        } else if (node.left == null) {
            return node.right;
        } else if (node.right == null) {
            return node.left;
        } else {
            Node successor = minimum(node.right);
            node.id = successor.id;
            node.right = removeNode(node.right, successor.id);
        }
        return node;
    }

    private Node minimum(Node node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }

    private void collectRange(
            Node node, int low, int high, List<Integer> result) {
        if (node == null) {
            return;
        }

        if (low < node.id) {
            collectRange(node.left, low, high, result);
        }
        if (low <= node.id && node.id <= high) {
            result.add(node.id);
        }
        if (node.id < high) {
            collectRange(node.right, low, high, result);
        }
    }

    private static String normalizeName(String name) {
        if (name == null || name.isBlank()) {
            return null;
        }
        return name.trim();
    }

    public static void main(String[] args) {
        Q11_BstHashDirectory directory = new Q11_BstHashDirectory();

        directory.add(50, "Amy");
        directory.add(30, "Ben");
        directory.add(70, "Cara");
        directory.add(20, "Dan");
        directory.add(40, "Eve");
        directory.add(60, "Finn");
        directory.add(80, "Gina");

        System.out.println("duplicate = " + directory.add(50, "Other"));
        System.out.println("invalid id = " + directory.add(0, "Zero"));
        System.out.println("blank name = " + directory.add(90, " "));
        System.out.println("find 40 = " + directory.findName(40));
        System.out.println("find missing = " + directory.findName(999));
        System.out.println("range 35..70 = "
                + directory.idsBetween(35, 70));
        System.out.println("reversed range = "
                + directory.idsBetween(70, 35));
        System.out.println("remove leaf = " + directory.remove(20));
        System.out.println("remove two-child root = " + directory.remove(50));
        System.out.println("remove missing = " + directory.remove(999));
        System.out.println("remaining ids = "
                + directory.idsBetween(Integer.MIN_VALUE, Integer.MAX_VALUE));
        System.out.println("size = " + directory.size());
    }
}

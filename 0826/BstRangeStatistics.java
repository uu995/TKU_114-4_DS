import java.util.ArrayList;
import java.util.List;

public class BstRangeStatistics {

    private static class Node {
        int key;
        Node left;
        Node right;

        Node(int key) {
            this.key = key;
        }
    }

    private Node root;

    public boolean add(int key) {
        if (root == null) {
            root = new Node(key);
            return true;
        }

        Node current = root;
        while (true) {
            if (key == current.key) {
                return false;
            }

            if (key < current.key) {
                if (current.left == null) {
                    current.left = new Node(key);
                    return true;
                }
                current = current.left;
            } else {
                if (current.right == null) {
                    current.right = new Node(key);
                    return true;
                }
                current = current.right;
            }
        }
    }

    public List<Integer> valuesBetween(int low, int high) {
        List<Integer> values = new ArrayList<>();

        if (low <= high) {
            collectBetween(root, low, high, values);
        }

        return values;
    }

    private void collectBetween(Node node, int low, int high,
            List<Integer> values) {
        if (node == null) {
            return;
        }

        if (low < node.key) {
            collectBetween(node.left, low, high, values);
        }
        if (low <= node.key && node.key <= high) {
            values.add(node.key);
        }
        if (node.key < high) {
            collectBetween(node.right, low, high, values);
        }
    }

    public int countBetween(int low, int high) {
        if (low > high) {
            return 0;
        }
        return countBetween(root, low, high);
    }

    private int countBetween(Node node, int low, int high) {
        if (node == null) {
            return 0;
        }
        if (node.key < low) {
            return countBetween(node.right, low, high);
        }
        if (node.key > high) {
            return countBetween(node.left, low, high);
        }

        return 1 + countBetween(node.left, low, high)
                + countBetween(node.right, low, high);
    }

    public long sumBetween(int low, int high) {
        if (low > high) {
            return 0;
        }
        return sumBetween(root, low, high);
    }

    private long sumBetween(Node node, int low, int high) {
        if (node == null) {
            return 0;
        }
        if (node.key < low) {
            return sumBetween(node.right, low, high);
        }
        if (node.key > high) {
            return sumBetween(node.left, low, high);
        }

        return node.key + sumBetween(node.left, low, high)
                + sumBetween(node.right, low, high);
    }

    private void printRange(int low, int high) {
        System.out.printf("range [%d, %d]%n", low, high);
        System.out.println("values = " + valuesBetween(low, high));
        System.out.println("count  = " + countBetween(low, high));
        System.out.println("sum    = " + sumBetween(low, high));
        System.out.println();
    }

    public static void main(String[] args) {
        BstRangeStatistics tree = new BstRangeStatistics();

        for (int key : new int[] { 50, 30, 70, 20, 40, 60, 80 }) {
            tree.add(key);
        }

        tree.printRange(35, 70);
        tree.printRange(81, 90);
        tree.printRange(70, 35);

        BstRangeStatistics emptyTree = new BstRangeStatistics();
        emptyTree.printRange(0, 100);
    }
}

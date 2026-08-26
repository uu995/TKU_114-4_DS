public class TreeShapeComparison {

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

    public int height() {
        return height(root);
    }

    private int height(Node node) {
        if (node == null) {
            return -1;
        }
        return 1 + Math.max(height(node.left), height(node.right));
    }

    public int searchComparisons(int key) {
        int comparisons = 0;
        Node current = root;

        while (current != null) {
            comparisons++;
            if (key == current.key) {
                return comparisons;
            }
            current = key < current.key ? current.left : current.right;
        }

        return comparisons;
    }

    public int totalComparisonsForExistingKeys(int first, int last) {
        int total = 0;
        for (int key = first; key <= last; key++) {
            total += searchComparisons(key);
        }
        return total;
    }

    private static TreeShapeComparison build(int[] insertionOrder) {
        TreeShapeComparison tree = new TreeShapeComparison();
        for (int key : insertionOrder) {
            tree.add(key);
        }
        return tree;
    }

    private static void printResult(String name, TreeShapeComparison tree) {
        System.out.println(name);
        System.out.println("height = " + tree.height());
        System.out.println("total comparisons for 1..15 = "
                + tree.totalComparisonsForExistingKeys(1, 15));
        System.out.println("comparisons for missing 16 = "
                + tree.searchComparisons(16));
        System.out.println();
    }

    public static void main(String[] args) {
        int[] ascending = {
            1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15
        };
        int[] descending = {
            15, 14, 13, 12, 11, 10, 9, 8, 7, 6, 5, 4, 3, 2, 1
        };
        int[] nearBalanced = {
            8, 4, 12, 2, 6, 10, 14, 1, 3, 5, 7, 9, 11, 13, 15
        };

        printResult("Ascending insertion", build(ascending));
        printResult("Descending insertion", build(descending));
        printResult("Near-balanced insertion", build(nearBalanced));
    }
}

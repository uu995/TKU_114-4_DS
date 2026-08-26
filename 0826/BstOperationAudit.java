import java.util.ArrayList;
import java.util.List;

public class BstOperationAudit {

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

    public boolean contains(int key) {
        Node current = root;

        while (current != null) {
            if (key == current.key) {
                return true;
            }
            current = key < current.key ? current.left : current.right;
        }

        return false;
    }

    public boolean remove(int key) {
        if (!contains(key)) {
            return false;
        }

        root = remove(root, key);
        return true;
    }

    private Node remove(Node node, int key) {
        if (key < node.key) {
            node.left = remove(node.left, key);
        } else if (key > node.key) {
            node.right = remove(node.right, key);
        } else if (node.left == null) {
            return node.right;
        } else if (node.right == null) {
            return node.left;
        } else {
            Node successor = findMinimum(node.right);
            node.key = successor.key;
            node.right = remove(node.right, successor.key);
        }

        return node;
    }

    private Node findMinimum(Node node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }

    public List<Integer> inorder() {
        List<Integer> values = new ArrayList<>();
        inorder(root, values);
        return values;
    }

    private void inorder(Node node, List<Integer> values) {
        if (node == null) {
            return;
        }

        inorder(node.left, values);
        values.add(node.key);
        inorder(node.right, values);
    }

    public int size() {
        return size(root);
    }

    private int size(Node node) {
        if (node == null) {
            return 0;
        }
        return 1 + size(node.left) + size(node.right);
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

    public boolean isValid() {
        return isValid(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private boolean isValid(Node node, long low, long high) {
        if (node == null) {
            return true;
        }

        if (node.key <= low || node.key >= high) {
            return false;
        }

        return isValid(node.left, low, node.key)
                && isValid(node.right, node.key, high);
    }

    private void audit(String operation, boolean result) {
        System.out.println("operation = " + operation);
        System.out.println("result    = " + result);
        System.out.println("inorder   = " + inorder());
        System.out.println("size      = " + size());
        System.out.println("height    = " + height());
        System.out.println("valid     = " + isValid());
        System.out.println();
    }

    public static void main(String[] args) {
        BstOperationAudit tree = new BstOperationAudit();

        for (int key : new int[] { 50, 30, 70, 20, 40, 60, 80, 65 }) {
            tree.audit("add " + key, tree.add(key));
        }

        tree.audit("add duplicate 40", tree.add(40));
        tree.audit("remove leaf 20", tree.remove(20));
        tree.audit("remove one-child node 60", tree.remove(60));
        tree.audit("remove two-child root 50", tree.remove(50));
        tree.audit("remove missing 999", tree.remove(999));
    }
}

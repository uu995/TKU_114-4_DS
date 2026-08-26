import java.util.ArrayList;
import java.util.List;

public class CompleteBstTestSuite {

    private static class Node {
        int key;
        Node left;
        Node right;

        Node(int key) {
            this.key = key;
        }
    }

    private static class Bst {
        Node root;

        boolean add(int key) {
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

        boolean contains(int key) {
            Node current = root;
            while (current != null) {
                if (key == current.key) {
                    return true;
                }
                current = key < current.key ? current.left : current.right;
            }
            return false;
        }

        boolean remove(int key) {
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
                Node successor = node.right;
                while (successor.left != null) {
                    successor = successor.left;
                }
                node.key = successor.key;
                node.right = remove(node.right, successor.key);
            }
            return node;
        }

        List<Integer> inorder() {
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

        List<Integer> range(int low, int high) {
            List<Integer> values = new ArrayList<>();
            if (low <= high) {
                range(root, low, high, values);
            }
            return values;
        }

        private void range(Node node, int low, int high,
                List<Integer> values) {
            if (node == null) {
                return;
            }
            if (low < node.key) {
                range(node.left, low, high, values);
            }
            if (low <= node.key && node.key <= high) {
                values.add(node.key);
            }
            if (node.key < high) {
                range(node.right, low, high, values);
            }
        }

        boolean isValid() {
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
    }

    private static int passed;
    private static int failed;

    private static void check(String description, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + description);
        } else {
            failed++;
            System.out.println("FAIL: " + description);
        }
    }

    public static void main(String[] args) {
        Bst tree = new Bst();

        check("empty inorder", tree.inorder().isEmpty());
        check("empty search", !tree.contains(10));
        check("empty remove", !tree.remove(10));
        check("empty range", tree.range(1, 9).isEmpty());
        check("empty tree valid", tree.isValid());

        check("add root", tree.add(50));
        check("add left", tree.add(30));
        check("add right", tree.add(70));
        check("add leaf 20", tree.add(20));
        check("add leaf 40", tree.add(40));
        check("add leaf 60", tree.add(60));
        check("add leaf 80", tree.add(80));
        check("add one-child setup 65", tree.add(65));
        check("duplicate rejected", !tree.add(40));
        check("existing search", tree.contains(65));
        check("missing search", !tree.contains(999));
        check("sorted inorder", tree.inorder().equals(
                List.of(20, 30, 40, 50, 60, 65, 70, 80)));
        check("range inclusive", tree.range(40, 70).equals(
                List.of(40, 50, 60, 65, 70)));
        check("reversed range empty", tree.range(70, 40).isEmpty());
        check("out-of-tree range empty", tree.range(90, 100).isEmpty());

        check("remove leaf", tree.remove(20));
        check("leaf absent", !tree.contains(20));
        check("remove one-child node", tree.remove(60));
        check("child preserved", tree.contains(65));
        check("remove two-child root", tree.remove(50));
        check("old root absent", !tree.contains(50));
        check("remove missing", !tree.remove(999));
        check("invariant after deletes", tree.isValid());
        check("final inorder", tree.inorder().equals(
                List.of(30, 40, 65, 70, 80)));

        Bst boundaryTree = new Bst();
        check("add minimum int", boundaryTree.add(Integer.MIN_VALUE));
        check("add maximum int", boundaryTree.add(Integer.MAX_VALUE));
        check("boundary tree valid", boundaryTree.isValid());

        System.out.printf("%nTotal: %d passed, %d failed%n", passed, failed);
        if (failed > 0) {
            throw new AssertionError("BST tests failed: " + failed);
        }
    }
}

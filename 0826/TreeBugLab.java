import java.util.ArrayList;
import java.util.List;

public class TreeBugLab {

    private static class Node {
        int key;
        Node left;
        Node right;

        Node(int key) {
            this.key = key;
        }
    }

    private static boolean wrongDirectionSearch(Node node, int key) {
        while (node != null) {
            if (key == node.key) {
                return true;
            }

            // 錯誤：小值往右、大值往左。
            node = key < node.key ? node.right : node.left;
        }
        return false;
    }

    private static boolean fixedSearch(Node node, int key) {
        while (node != null) {
            if (key == node.key) {
                return true;
            }

            node = key < node.key ? node.left : node.right;
        }
        return false;
    }

    private static void wrongInorder(Node node, List<Integer> values) {
        if (node == null) {
            return;
        }

        wrongInorder(node.right, values);
        values.add(node.key);
        wrongInorder(node.left, values);
    }

    private static void fixedInorder(Node node, List<Integer> values) {
        if (node == null) {
            return;
        }

        fixedInorder(node.left, values);
        values.add(node.key);
        fixedInorder(node.right, values);
    }

    private static Node wrongRemoveOneChild(Node node, int key) {
        if (node == null) {
            return null;
        }
        if (key < node.key) {
            node.left = wrongRemoveOneChild(node.left, key);
        } else if (key > node.key) {
            node.right = wrongRemoveOneChild(node.right, key);
        } else {
            // 錯誤：直接回傳 null，會遺失仍存在的子樹。
            return null;
        }
        return node;
    }

    private static Node fixedRemove(Node node, int key) {
        if (node == null) {
            return null;
        }
        if (key < node.key) {
            node.left = fixedRemove(node.left, key);
        } else if (key > node.key) {
            node.right = fixedRemove(node.right, key);
        } else if (node.left == null) {
            return node.right;
        } else if (node.right == null) {
            return node.left;
        }
        return node;
    }

    private static boolean wrongLocalValidation(Node node) {
        if (node == null) {
            return true;
        }

        boolean leftOkay = node.left == null || node.left.key < node.key;
        boolean rightOkay = node.right == null || node.right.key > node.key;
        return leftOkay && rightOkay
                && wrongLocalValidation(node.left)
                && wrongLocalValidation(node.right);
    }

    private static boolean fixedValidation(Node node, long low, long high) {
        if (node == null) {
            return true;
        }
        if (node.key <= low || node.key >= high) {
            return false;
        }

        return fixedValidation(node.left, low, node.key)
                && fixedValidation(node.right, node.key, high);
    }

    private static Node basicTree() {
        Node root = new Node(10);
        root.left = new Node(5);
        root.right = new Node(15);
        return root;
    }

    public static void main(String[] args) {
        Node searchTree = basicTree();
        System.out.println("1. 搜尋方向顛倒");
        System.out.println("錯誤版本搜尋 5 = "
                + wrongDirectionSearch(searchTree, 5));
        System.out.println("修正版搜尋 5   = " + fixedSearch(searchTree, 5));

        List<Integer> wrongOrder = new ArrayList<>();
        List<Integer> fixedOrder = new ArrayList<>();
        wrongInorder(searchTree, wrongOrder);
        fixedInorder(searchTree, fixedOrder);
        System.out.println("\n2. inorder 左右順序錯誤");
        System.out.println("錯誤版本 = " + wrongOrder);
        System.out.println("修正版   = " + fixedOrder);

        Node wrongDeleteTree = new Node(10);
        wrongDeleteTree.right = new Node(15);
        wrongDeleteTree.right.right = new Node(20);
        wrongDeleteTree = wrongRemoveOneChild(wrongDeleteTree, 15);

        Node fixedDeleteTree = new Node(10);
        fixedDeleteTree.right = new Node(15);
        fixedDeleteTree.right.right = new Node(20);
        fixedDeleteTree = fixedRemove(fixedDeleteTree, 15);
        System.out.println("\n3. 刪除節點時遺失子樹");
        System.out.println("錯誤版本仍有 20 = "
                + fixedSearch(wrongDeleteTree, 20));
        System.out.println("修正版仍有 20   = "
                + fixedSearch(fixedDeleteTree, 20));

        Node invalidTree = new Node(10);
        invalidTree.left = new Node(5);
        invalidTree.left.right = new Node(12);
        System.out.println("\n4. 只比較直接子節點的驗證錯誤");
        System.out.println("錯誤版本判定 = "
                + wrongLocalValidation(invalidTree));
        System.out.println("修正版判定   = "
                + fixedValidation(invalidTree, Long.MIN_VALUE, Long.MAX_VALUE));
    }
}

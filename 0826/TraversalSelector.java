public class TraversalSelector {

    private static class Node {
        String value;
        Node left;
        Node right;

        Node(String value) {
            this.value = value;
        }
    }

    private static String preorder(Node node) {
        if (node == null) {
            return "";
        }

        return join(node.value, preorder(node.left), preorder(node.right));
    }

    private static String inorder(Node node) {
        if (node == null) {
            return "";
        }

        if (node.left == null && node.right == null) {
            return node.value;
        }

        return "(" + inorder(node.left) + " " + node.value + " "
                + inorder(node.right) + ")";
    }

    private static String postorder(Node node) {
        if (node == null) {
            return "";
        }

        return join(postorder(node.left), postorder(node.right), node.value);
    }

    private static String join(String... parts) {
        StringBuilder result = new StringBuilder();

        for (String part : parts) {
            if (part != null && !part.isBlank()) {
                if (result.length() > 0) {
                    result.append(' ');
                }
                result.append(part);
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {
        Node multiply = new Node("*");
        multiply.left = new Node("A");
        multiply.right = new Node("B");

        Node subtract = new Node("-");
        subtract.left = new Node("C");
        subtract.right = new Node("D");

        Node root = new Node("+");
        root.left = multiply;
        root.right = subtract;

        System.out.println("Prefix  : " + preorder(root));
        System.out.println("Infix   : " + inorder(root));
        System.out.println("Postfix : " + postorder(root));
    }
}

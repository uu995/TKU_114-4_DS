import java.util.ArrayList;
import java.util.List;

public class MemberBstIndex {

    public static class Member {
        private final int memberId;
        private final String name;
        private String email;

        public Member(int memberId, String name, String email) {
            this.memberId = memberId;
            this.name = name == null ? "" : name.trim();
            this.email = requireEmail(email);
        }

        private static String requireEmail(String email) {
            if (email == null || email.isBlank()) {
                throw new IllegalArgumentException("email 不可為空白");
            }
            return email.trim();
        }

        public int getMemberId() {
            return memberId;
        }

        public String getName() {
            return name;
        }

        public String getEmail() {
            return email;
        }

        private void setEmail(String email) {
            this.email = requireEmail(email);
        }

        @Override
        public String toString() {
            return memberId + ":" + name + " <" + email + ">";
        }
    }

    private static class Node {
        Member member;
        Node left;
        Node right;

        Node(Member member) {
            this.member = member;
        }
    }

    private Node root;

    public boolean add(Member member) {
        if (member == null) {
            return false;
        }
        if (root == null) {
            root = new Node(member);
            return true;
        }

        Node current = root;
        while (true) {
            int id = member.getMemberId();
            int currentId = current.member.getMemberId();

            if (id == currentId) {
                return false;
            }
            if (id < currentId) {
                if (current.left == null) {
                    current.left = new Node(member);
                    return true;
                }
                current = current.left;
            } else {
                if (current.right == null) {
                    current.right = new Node(member);
                    return true;
                }
                current = current.right;
            }
        }
    }

    public Member find(int memberId) {
        Node node = findNode(memberId);
        return node == null ? null : node.member;
    }

    private Node findNode(int memberId) {
        Node current = root;
        while (current != null) {
            int currentId = current.member.getMemberId();
            if (memberId == currentId) {
                return current;
            }
            current = memberId < currentId ? current.left : current.right;
        }
        return null;
    }

    public boolean updateEmail(int memberId, String newEmail) {
        Node node = findNode(memberId);
        if (node == null || newEmail == null || newEmail.isBlank()) {
            return false;
        }

        node.member.setEmail(newEmail);
        return true;
    }

    public boolean remove(int memberId) {
        if (findNode(memberId) == null) {
            return false;
        }

        root = remove(root, memberId);
        return true;
    }

    private Node remove(Node node, int memberId) {
        int currentId = node.member.getMemberId();

        if (memberId < currentId) {
            node.left = remove(node.left, memberId);
        } else if (memberId > currentId) {
            node.right = remove(node.right, memberId);
        } else if (node.left == null) {
            return node.right;
        } else if (node.right == null) {
            return node.left;
        } else {
            Node successor = minimum(node.right);
            node.member = successor.member;
            node.right = remove(node.right, successor.member.getMemberId());
        }

        return node;
    }

    private Node minimum(Node node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }

    public List<Member> inorder() {
        List<Member> members = new ArrayList<>();
        inorder(root, members);
        return members;
    }

    private void inorder(Node node, List<Member> members) {
        if (node == null) {
            return;
        }

        inorder(node.left, members);
        members.add(node.member);
        inorder(node.right, members);
    }

    public static void main(String[] args) {
        MemberBstIndex index = new MemberBstIndex();

        System.out.println("add 102 = "
                + index.add(new Member(102, "Amy", "amy@example.com")));
        System.out.println("add 101 = "
                + index.add(new Member(101, "Ben", "ben@example.com")));
        System.out.println("add 103 = "
                + index.add(new Member(103, "Cara", "cara@example.com")));
        System.out.println("duplicate 102 = "
                + index.add(new Member(102, "Other", "other@example.com")));
        System.out.println("find 101 = " + index.find(101));
        System.out.println("find missing = " + index.find(999));
        System.out.println("update email = "
                + index.updateEmail(101, "ben.new@example.com"));
        System.out.println("blank email = " + index.updateEmail(101, "  "));
        System.out.println("remove 102 = " + index.remove(102));
        System.out.println("sorted members = " + index.inorder());
    }
}

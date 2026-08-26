import java.util.ArrayList;
import java.util.List;

public class OrderManagementBst {

    public enum Status {
        NEW,
        PROCESSING,
        COMPLETED,
        CANCELLED
    }

    public static class Order {
        private final int orderId;
        private final String customer;
        private final double amount;
        private Status status;

        public Order(int orderId, String customer, double amount, Status status) {
            this.orderId = orderId;
            this.customer = customer == null ? "" : customer.trim();
            this.amount = Math.max(0, amount);
            this.status = status == null ? Status.NEW : status;
        }

        public int getOrderId() {
            return orderId;
        }

        public double getAmount() {
            return amount;
        }

        public Status getStatus() {
            return status;
        }

        @Override
        public String toString() {
            return orderId + " " + customer + " $"
                    + String.format("%.2f", amount) + " [" + status + "]";
        }
    }

    private static class Node {
        Order order;
        Node left;
        Node right;

        Node(Order order) {
            this.order = order;
        }
    }

    private Node root;

    public boolean add(Order order) {
        if (order == null) {
            return false;
        }
        if (root == null) {
            root = new Node(order);
            return true;
        }

        Node current = root;
        while (true) {
            int id = order.getOrderId();
            int currentId = current.order.getOrderId();

            if (id == currentId) {
                return false;
            }
            if (id < currentId) {
                if (current.left == null) {
                    current.left = new Node(order);
                    return true;
                }
                current = current.left;
            } else {
                if (current.right == null) {
                    current.right = new Node(order);
                    return true;
                }
                current = current.right;
            }
        }
    }

    public Order find(int orderId) {
        Node node = findNode(orderId);
        return node == null ? null : node.order;
    }

    private Node findNode(int orderId) {
        Node current = root;
        while (current != null) {
            int currentId = current.order.getOrderId();
            if (orderId == currentId) {
                return current;
            }
            current = orderId < currentId ? current.left : current.right;
        }
        return null;
    }

    public boolean updateStatus(int orderId, Status newStatus) {
        Node node = findNode(orderId);
        if (node == null || newStatus == null) {
            return false;
        }

        node.order.status = newStatus;
        return true;
    }

    public boolean cancel(int orderId) {
        return updateStatus(orderId, Status.CANCELLED);
    }

    public boolean remove(int orderId) {
        Node node = findNode(orderId);
        if (node == null || node.order.getStatus() != Status.CANCELLED) {
            return false;
        }

        root = remove(root, orderId);
        return true;
    }

    private Node remove(Node node, int orderId) {
        int currentId = node.order.getOrderId();
        if (orderId < currentId) {
            node.left = remove(node.left, orderId);
        } else if (orderId > currentId) {
            node.right = remove(node.right, orderId);
        } else if (node.left == null) {
            return node.right;
        } else if (node.right == null) {
            return node.left;
        } else {
            Node successor = minimum(node.right);
            node.order = successor.order;
            node.right = remove(node.right, successor.order.getOrderId());
        }
        return node;
    }

    private Node minimum(Node node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }

    public List<Order> range(int low, int high) {
        List<Order> orders = new ArrayList<>();
        if (low <= high) {
            range(root, low, high, orders);
        }
        return orders;
    }

    private void range(Node node, int low, int high, List<Order> orders) {
        if (node == null) {
            return;
        }

        int orderId = node.order.getOrderId();
        if (low < orderId) {
            range(node.left, low, high, orders);
        }
        if (low <= orderId && orderId <= high) {
            orders.add(node.order);
        }
        if (orderId < high) {
            range(node.right, low, high, orders);
        }
    }

    public double totalAmount() {
        return totalAmount(root);
    }

    private double totalAmount(Node node) {
        if (node == null) {
            return 0;
        }
        return node.order.getAmount()
                + totalAmount(node.left)
                + totalAmount(node.right);
    }

    public static void main(String[] args) {
        OrderManagementBst orders = new OrderManagementBst();

        orders.add(new Order(200, "Amy", 1200, Status.NEW));
        orders.add(new Order(100, "Ben", -50, null));
        orders.add(new Order(300, "Cara", 800, Status.PROCESSING));
        orders.add(new Order(250, "Dan", 450, Status.COMPLETED));

        System.out.println("duplicate = "
                + orders.add(new Order(200, "Other", 1, Status.NEW)));
        System.out.println("find 250 = " + orders.find(250));
        System.out.println("update missing = "
                + orders.updateStatus(999, Status.COMPLETED));
        System.out.println("remove active = " + orders.remove(200));
        System.out.println("cancel 200 = " + orders.cancel(200));
        System.out.println("remove cancelled root = " + orders.remove(200));
        System.out.println("range 100..260 = " + orders.range(100, 260));
        System.out.println("invalid range = " + orders.range(300, 100));
        System.out.printf("total amount = %.2f%n", orders.totalAmount());
    }
}

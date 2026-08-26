import java.util.ArrayList;

import java.util.List;

public class Q11_BstDeletion  {
    
    private static class Node  {
         int value;
         Node left, right;
         Node(int value)  {
             this.value = value;
             
        }
         
    }
    
    private Node root;
    
    public boolean add(int value)  {
         if (root == null)  {
             root = new Node(value);
             return true;
             
        }
         Node n = root;
         while (true)  {
             if (n.value == value) return false;
             if (value < n.value)  {
                 if (n.left == null)  {
                     n.left = new Node(value);
                     return true;
                     
                }
                 n = n.left;
                 
            }
             else  {
                 if (n.right == null)  {
                     n.right = new Node(value);
                     return true;
                     
                }
                 n = n.right;
                 
            }
             
        }
         
    }
    
    public boolean contains(int value)  {
         Node n = root;
         while (n != null)  {
             if (n.value == value) return true;
             n = value < n.value ? n.left : n.right;
             
        }
         return false;
         
    }
    
    public boolean remove(int value)  {
         if (!contains(value)) return false;
         root = remove(root, value);
         return true;
         
    }
    
    private Node remove(Node node, int value)  {
         if (value < node.value) node.left = remove(node.left, value);
         else if (value > node.value) node.right = remove(node.right, value);
         else  {
             if (node.left == null) return node.right;
             if (node.right == null) return node.left;
             Node successor = node.right;
             while (successor.left != null) successor = successor.left;
             node.value = successor.value;
             node.right = remove(node.right, successor.value);
             
        }
         return node;
         
    }
    
    public int size()  {
         return size(root);
         
    }
     private int size(Node n)  {
         return n == null ? 0 : 1 + size(n.left) + size(n.right);
         
    }
    
    public List<Integer> inorder()  {
         List<Integer> r = new ArrayList<>();
         in(root, r);
         return r;
         
    }
     private void in(Node n, List<Integer> r)  {
         if (n != null)  {
             in(n.left, r);
             r.add(n.value);
             in(n.right, r);
             
        }
         
    }
    
    public boolean isValid()  {
         return valid(root, Long.MIN_VALUE, Long.MAX_VALUE);
         
    }
     private boolean valid(Node n, long low, long high)  {
         return n == null || (n.value > low && n.value < high && valid(n.left, low, n.value) && valid(n.right, n.value, high));
         
    }
    

}


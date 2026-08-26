import java.util.ArrayList;

import java.util.List;

public class Q10_BstDirectory  {
    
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
        
        Node current = root;
        
        while (true)  {
            
            if (value == current.value) return false;
            
            if (value < current.value)  {
                 if (current.left == null)  {
                     current.left = new Node(value);
                     return true;
                     
                }
                 current = current.left;
                 
            }
            
            else  {
                 if (current.right == null)  {
                     current.right = new Node(value);
                     return true;
                     
                }
                 current = current.right;
                 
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
    
    public int size()  {
         return size(root);
         
    }
    
    private int size(Node n)  {
         return n == null ? 0 : 1 + size(n.left) + size(n.right);
         
    }
    
    public List<Integer> searchPath(int target)  {
         List<Integer> path = new ArrayList<>();
         Node n = root;
         while (n != null)  {
             path.add(n.value);
             if (n.value == target) break;
             n = target < n.value ? n.left : n.right;
             
        }
         return path;
         
    }
    
    public List<Integer> inorder()  {
         List<Integer> result = new ArrayList<>();
         inorder(root, result);
         return result;
         
    }
    
    private void inorder(Node n, List<Integer> result)  {
         if (n != null)  {
             inorder(n.left, result);
             result.add(n.value);
             inorder(n.right, result);
             
        }
         
    }
    
    public boolean isValid()  {
         return valid(root, Long.MIN_VALUE, Long.MAX_VALUE);
         
    }
    
    private boolean valid(Node n, long low, long high)  {
         return n == null || (n.value > low && n.value < high && valid(n.left, low, n.value) && valid(n.right, n.value, high));
         
    }
    

}


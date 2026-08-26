import java.util.ArrayList;

import java.util.List;

public class Q12_StudentBstSystem  {
    
    public static class Student  {
        
        private final int id;
        
        private final String name;
        
        private int score;
        

        public Student(int id, String name, int score)  {
            
            if (id <= 0 || name == null || name.isBlank()) throw new IllegalArgumentException();
            
            this.id = id;
            
            this.name = name.trim();
            
            this.score = Math.max(0, Math.min(100, score));
            
        
        }
        
        public int getId()  {
             return id;
             
        }
        
        public String getName()  {
             return name;
             
        }
        
        public int getScore()  {
             return score;
             
        }
        
        private void setScore(int score)  {
             this.score = Math.max(0, Math.min(100, score));
             
        }
        
        @Override public String toString()  {
             return id + "|" + name + "|" + score;
             
        }
        
    
    }
    
    private static class Node  {
         Student student;
         Node left, right;
         Node(Student student)  {
             this.student = student;
             
        }
         
    }
    
    private Node root;
    
    public boolean add(Student student)  {
         if (student == null) return false;
         if (root == null)  {
             root = new Node(student);
             return true;
             
        }
         Node n = root;
         while (true)  {
             if (student.id == n.student.id) return false;
             if (student.id < n.student.id)  {
                 if (n.left == null)  {
                     n.left = new Node(student);
                     return true;
                     
                }
                 n = n.left;
                 
            }
             else  {
                 if (n.right == null)  {
                     n.right = new Node(student);
                     return true;
                     
                }
                 n = n.right;
                 
            }
             
        }
         
    }
    
    public Student find(int id)  {
         Node n = root;
         while (n != null)  {
             if (id == n.student.id) return n.student;
             n = id < n.student.id ? n.left : n.right;
             
        }
         return null;
         
    }
    
    public boolean updateScore(int id, int score)  {
         Student student = find(id);
         if (student == null) return false;
         student.setScore(score);
         return true;
         
    }
    
    public boolean remove(int id)  {
         if (find(id) == null) return false;
         root = remove(root, id);
         return true;
         
    }
    
    private Node remove(Node n, int id)  {
         if (id < n.student.id) n.left = remove(n.left, id);
         else if (id > n.student.id) n.right = remove(n.right, id);
         else  {
             if (n.left == null) return n.right;
             if (n.right == null) return n.left;
             Node successor = n.right;
             while (successor.left != null) successor = successor.left;
             n.student = successor.student;
             n.right = remove(n.right, successor.student.id);
             
        }
         return n;
         
    }
    
    public List<Student> studentsBetween(int lowId, int highId)  {
         List<Student> result = new ArrayList<>();
         if (lowId <= highId) range(root, lowId, highId, result);
         return result;
         
    }
    
    private void range(Node n, int low, int high, List<Student> result)  {
         if (n == null) return;
         if (n.student.id > low) range(n.left, low, high, result);
         if (n.student.id >= low && n.student.id <= high) result.add(n.student);
         if (n.student.id < high) range(n.right, low, high, result);
         
    }
    
    public List<Student> inorder()  {
         List<Student> result = new ArrayList<>();
         all(root, result);
         return result;
         
    }
    
    private void all(Node n, List<Student> result)  {
         if (n != null)  {
             all(n.left, result);
             result.add(n.student);
             all(n.right, result);
             
        }
         
    }
    

}


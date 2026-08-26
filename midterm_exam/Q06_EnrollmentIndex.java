import java.util.*;
 public class Q06_EnrollmentIndex  {
    private final Map<String,Set<String>> m=new HashMap<>();
    private boolean ok(String s) {
        return s!=null&&!s.isBlank();
        
    }
    public boolean enroll(String c,String s) {
        return ok(c)&&ok(s)&&m.computeIfAbsent(c,k->new HashSet<>()).add(s);
        
    }
    public boolean drop(String c,String s) {
        if(!ok(c)||!ok(s)||!m.containsKey(c))return false;
        boolean x=m.get(c).remove(s);
        if(m.get(c).isEmpty())m.remove(c);
        return x;
        
    }
    public int courseSize(String c) {
        return m.containsKey(c)?m.get(c).size():0;
        
    }
    public List<String> studentsOf(String c) {
        return c==null?new ArrayList<>():m.containsKey(c)?m.get(c).stream().sorted().toList():new ArrayList<>();
        
    }
    public List<String> coursesOf(String s) {
        return s==null?new ArrayList<>():m.entrySet().stream().filter(e->e.getValue().contains(s)).map(Map.Entry::getKey).sorted().toList();
        
    }
    public Map<String,Integer> summary() {
        Map<String,Integer>r=new TreeMap<>();
        m.forEach((k,v)->r.put(k,v.size()));
        return r;
        
    }
    
}


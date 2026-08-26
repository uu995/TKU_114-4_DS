public class BstDeleteTestSuite  {
    public static void main(String[]a) {
        BstCore t=new BstCore();
        System.out.println(t.remove(1));
        t.add(5);
        t.remove(5);
        t.add(5);
        t.add(3);
        t.remove(5);
        t.add(5);
        t.add(7);
        t.remove(5);
        while(t.size()>0)t.remove(t.in().get(0));
        System.out.println("empty="+t.size()+" valid="+t.valid());
        
    }
    
}


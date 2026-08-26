public class BstInvariantChecker  {
    public static void main(String[]a) {
        BstCore t=new BstCore();
        for(int x:new int[] {
            50,30,70,20,40
        }
        )t.add(x);
        System.out.println(t.valid());
        t.root.l.r.k=90;
        System.out.println("deep invalid="+t.valid());
        
    }
    
}


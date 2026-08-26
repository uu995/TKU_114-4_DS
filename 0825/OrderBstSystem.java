public class OrderBstSystem  {
    public static void main(String[]a) {
        BstCore t=new BstCore();
        for(int x:new int[] {
            300,100,500,200
        }
        )t.add(x);
        System.out.println("find="+t.has(200));
        System.out.println("cancel="+t.remove(300)+" report="+t.in()+" summary="+t.size());
        
    }
    
}


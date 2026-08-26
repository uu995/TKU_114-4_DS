public class ProductInventoryBst  {
    public static void main(String[]a) {
        BstCore t=new BstCore();
        t.add(300);
        t.add(100);
        System.out.println("find="+t.has(100));
        System.out.println("delete="+t.remove(100)+" "+t.in());
        
    }
    
}


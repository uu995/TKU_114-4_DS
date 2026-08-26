public class SkewedBstReport  {
    public static void main(String[]a) {
        BstCore s=new BstCore(),b=new BstCore();
        for(int x:new int[] {
            1,2,3,4,5,6,7
        }
        )s.add(x);
        for(int x:new int[] {
            4,2,6,1,3,5,7
        }
        )b.add(x);
        System.out.println("skewed size="+s.size()+" height="+s.h());
        System.out.println("balanced size="+b.size()+" height="+b.h());
        
    }
    
}


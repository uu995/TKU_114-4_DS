public class BstDuplicateCounter  {
    public static void main(String[]a) {
        BstCore t=new BstCore();
        for(int x:new int[] {
            5,3,7,3,5
        }
        ) {
            BstCore.N n=t.find(x);
            if(n==null)t.add(x);
            else n.c++;
            
        }
        for(int x:t.in())System.out.print(x+"("+t.find(x).c+") ");
        
    }
    
}


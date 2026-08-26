public class BstDeleteCases  {
    public static void main(String[]a) {
        BstCore t=new BstCore();
        for(int x:new int[] {
            50,30,70,20,40,60,80,65
        }
        )t.add(x);
        for(int x:new int[] {
            20,60,50
        }
        )System.out.println("remove="+x+" "+t.remove(x)+" in="+t.in()+" size="+t.size()+" valid="+t.valid());
        
    }
    
}


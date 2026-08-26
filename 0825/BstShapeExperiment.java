public class BstShapeExperiment  {
    public static void main(String[]a) {
        int[]v=new int[15];
        for(int i=0;i<15;i++)v[i]=i;
        BstCore s=new BstCore();
        for(int x:v)s.add(x);
        System.out.println("sorted height="+s.h());
        
    }
    
}


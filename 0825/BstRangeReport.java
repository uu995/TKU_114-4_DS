public class BstRangeReport  {
    static void p(BstCore.N n,int a,int b) {
        if(n==null||a>b)return;
        if(n.k>a)p(n.l,a,b);
        if(n.k>=a&&n.k<=b)System.out.print(n.k+" ");
        if(n.k<b)p(n.r,a,b);
        
    }
    public static void main(String[]x) {
        BstCore t=new BstCore();
        for(int i:new int[] {
            50,30,70,20,40,60,80
        }
        )t.add(i);
        System.out.println("min="+t.in().get(0)+" max="+t.in().get(t.size()-1));
        p(t.root,30,70);
        
    }
    
}


public class BstSearchTrace  {
    public static void main(String[]a) {
        BstCore t=new BstCore();
        for(int x:new int[] {
            50,30,70,20,40,60,80
        }
        )t.add(x);
        for(int x:new int[] {
            50,20,70,65
        }
        ) {
            BstCore.N n=t.root;
            int c=0;
            while(n!=null) {
                c++;
                System.out.print(n.k+" ");
                if(n.k==x)break;
                n=x<n.k?n.l:n.r;
                
            }
            System.out.println(" target="+x+" found="+(n!=null)+" comparisons="+c);
            
        }
        
    }
    
}


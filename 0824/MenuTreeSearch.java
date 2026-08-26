public class MenuTreeSearch  {
    static class N {
        String v;
        N l,r;
        N(String v) {
            this.v=v;

        }

    }
    static boolean contains(N n,String x) {
        return n!=null&&x!=null&&(n.v.equals(x)||contains(n.l,x)||contains(n.r,x));

    }
    static int depth(N n,String x,int d) {
        if(n==null||x==null)return-1;
        if(n.v.equals(x))return d;
        int z=depth(n.l,x,d+1);
        return z>=0?z:depth(n.r,x,d+1);

    }
    static int leaves(N n) {
        return n==null?0:n.l==null&&n.r==null?1:leaves(n.l)+leaves(n.r);

    }
    static void pre(N n) {
        if(n==null)return;
        System.out.print(n.v+" ");
        pre(n.l);
        pre(n.r);

    }
    public static void main(String[]a) {
        N r=new N("Main");
        r.l=new N("File");
        r.r=new N("Edit");
        r.l.l=new N("Open");
        pre(r);
        System.out.println("\nOpen="+contains(r,"Open")+" depth="+depth(r,"Open",0)+" none="+depth(r,"X",0)+" leaves="+leaves(r));

    }

}

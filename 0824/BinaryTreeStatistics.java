public class BinaryTreeStatistics  {
    static class N {
        int v;
        N l,r;
        N(int v) {
            this.v=v;

        }

    }
    static int size(N n) {
        return n==null?0:1+size(n.l)+size(n.r);

    }
    static int sum(N n) {
        return n==null?0:n.v+sum(n.l)+sum(n.r);

    }
    static Integer max(N n) {
        if(n==null)return null;
        Integer l=max(n.l),r=max(n.r);
        return Math.max(n.v,Math.max(l==null?n.v:l,r==null?n.v:r));

    }
    static int leaves(N n) {
        return n==null?0:n.l==null&&n.r==null?1:leaves(n.l)+leaves(n.r);

    }
    static int height(N n) {
        return n==null?-1:1+Math.max(height(n.l),height(n.r));

    }
    static boolean contains(N n,int x) {
        return n!=null&&(n.v==x||contains(n.l,x)||contains(n.r,x));

    }
    public static void main(String[]a) {
        N r=new N(5);
        r.l=new N(2);
        r.r=new N(9);
        System.out.println(size(r)+" "+sum(r)+" "+max(r)+" "+leaves(r)+" "+height(r)+" "+contains(r,9));
        System.out.println("empty max="+max(null));

    }

}

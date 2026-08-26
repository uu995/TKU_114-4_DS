public class BinaryTreeStructureReport  {
    static class N {
        String v;
        N l,r;
        N(String v) {
            this.v=v;

        }

    }
    static int size(N n) {
        return n==null?0:1+size(n.l)+size(n.r);

    }
    static int leaves(N n) {
        return n==null?0:n.l==null&&n.r==null?1:leaves(n.l)+leaves(n.r);

    }
    static int height(N n) {
        return n==null?-1:1+Math.max(height(n.l),height(n.r));

    }
    static void showLeaves(N n) {
        if(n==null)return;
        if(n.l==null&&n.r==null)System.out.print(n.v+" ");
        showLeaves(n.l);
        showLeaves(n.r);

    }
    public static void main(String[]a) {
        N r=new N("A");
        r.l=new N("B");
        r.r=new N("C");
        r.l.l=new N("D");
        r.l.r=new N("E");
        r.r.l=new N("F");
        r.r.r=new N("G");
        System.out.print("root="+r.v+" leaves=");
        showLeaves(r);
        System.out.println(" size="+size(r)+" leafCount="+leaves(r)+" height="+height(r));
        System.out.println("empty="+height(null)+", single="+height(new N("X")));

    }

}

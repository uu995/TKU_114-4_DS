public class ThreeTraversalPractice  {
    static class N {
        String v;
        N l,r;
        N(String v) {
            this.v=v;

        }

    }
    static void pre(N n) {
        if(n==null)return;
        System.out.print(n.v+" ");
        pre(n.l);
        pre(n.r);

    }
    static void in(N n) {
        if(n==null)return;
        in(n.l);
        System.out.print(n.v+" ");
        in(n.r);

    }
    static void post(N n) {
        if(n==null)return;
        post(n.l);
        post(n.r);
        System.out.print(n.v+" ");

    }
    public static void main(String[]a) {
        N m=new N("M");
        m.l=new N("F");
        m.l.l=new N("B");
        m.r=new N("T");
        m.r.l=new N("R");
        m.r.r=new N("Z");
        pre(m);
        System.out.println();
        in(m);
        System.out.println();
        post(m);

    }

}

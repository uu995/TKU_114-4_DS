import java.util.*;
public class LevelOrderByLine  {
    static class N {
        String v;
        N l,r;
        N(String v) {
            this.v=v;

        }

    }
    static void print(N r) {
        if(r==null) {
            System.out.println("empty");
            return;

        }
        Queue<N>q=new ArrayDeque<>();
        q.offer(r);
        while(!q.isEmpty()) {
            int n=q.size();
            System.out.print("count="+n+" ");
            while(n-->0) {
                N x=q.poll();
                System.out.print(x.v+" ");
                if(x.l!=null)q.offer(x.l);
                if(x.r!=null)q.offer(x.r);

            }
            System.out.println();

        }

    }
    public static void main(String[]a) {
        N r=new N("A");
        r.l=new N("B");
        r.r=new N("C");
        r.l.l=new N("D");
        print(r);
        print(null);

    }

}

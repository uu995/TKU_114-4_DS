import java.util.*;

public class TraversalResultCollector  {
    static class N {
        String v;
        N l,r;
        N(String v) {
            this.v=v;

        }

    }
    static List<String> dfs(N r,int type) {
        List<String>x=new ArrayList<>();
        go(r,type,x);
        return x;

    }
    static void go(N n,int t,List<String>x) {
        if(n==null)return;
        if(t==0)x.add(n.v);
        go(n.l,t,x);
        if(t==1)x.add(n.v);
        go(n.r,t,x);
        if(t==2)x.add(n.v);

    }
    static List<String> level(N r) {
        List<String>x=new ArrayList<>();
        if(r==null)return x;
        Queue<N>q=new ArrayDeque<>();
        q.offer(r);
        while(!q.isEmpty()) {
            N n=q.poll();
            x.add(n.v);
            if(n.l!=null)q.offer(n.l);
            if(n.r!=null)q.offer(n.r);

        }
        return x;

    }
    public static void main(String[]a) {
        N one=new N("A"),left=new N("A");
        left.l=new N("B");
        N full=new N("A");
        full.l=new N("B");
        full.r=new N("C");
        N irregular=new N("A");
        irregular.l=new N("B");
        irregular.r=new N("C");
        irregular.l.r=new N("D");
        for(N n:new N[] {
            null,one,left,full,irregular
        }
        )System.out.println(dfs(n,0)+" "+dfs(n,1)+" "+dfs(n,2)+" "+level(n));

    }

}

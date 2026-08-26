import java.util.*;
public class OrganizationTreeReport  {
    static class N {
        String v;
        N l,r;
        N(String v) {
            this.v=v;

        }

    }
    static N parent(N n,String x) {
        if(n==null)return null;
        if((n.l!=null&&n.l.v.equals(x))||(n.r!=null&&n.r.v.equals(x)))return n;
        N p=parent(n.l,x);
        return p!=null?p:parent(n.r,x);

    }
    static int depth(N n,String x,int d) {
        if(n==null)return-1;
        if(n.v.equals(x))return d;
        int z=depth(n.l,x,d+1);
        return z<0?depth(n.r,x,d+1):z;

    }
    static List<String> path(N n,String x) {
        List<String>r=new ArrayList<>();
        path(n,x,r);
        return r;

    }
    static boolean path(N n,String x,List<String>r) {
        if(n==null)return false;
        r.add(n.v);
        if(n.v.equals(x)||path(n.l,x,r)||path(n.r,x,r))return true;
        r.remove(r.size()-1);
        return false;

    }
    static void levels(N r) {
        if(r==null)return;
        Queue<N>q=new ArrayDeque<>();
        q.offer(r);
        while(!q.isEmpty()) {
            int c=q.size();
            while(c-->0) {
                N n=q.poll();
                System.out.print(n.v+" ");
                if(n.l!=null)q.offer(n.l);
                if(n.r!=null)q.offer(n.r);

            }
            System.out.println();

        }

    }
    public static void main(String[]a) {
        N r=new N("CEO");
        r.l=new N("Sales");
        r.r=new N("Tech");
        r.r.l=new N("Platform");
        System.out.println("parent="+parent(r,"Platform").v+" depth="+depth(r,"Platform",0)+" path="+path(r,"Platform")+" none="+path(r,"HR"));
        levels(r);

    }

}

import java.util.*;

public class TraversalTestReport  {
    static class N {
        String v;
        N l,r;
        N(String v) {
            this.v=v;

        }

    }
    static List<String> walk(N n,int type) {
        List<String>x=new ArrayList<>();
        go(n,type,x);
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
    static void test(String label,N n,List<List<String>> expected) {
        List<List<String>> actual=List.of(walk(n,0),walk(n,1),walk(n,2),level(n));
        String[] names= {
            "pre","in","post","level"
        }
        ;
        System.out.println(label);
        for(int i=0;i<4;i++)System.out.println(names[i]+" expected="+expected.get(i)+" actual="+actual.get(i)+" same="+expected.get(i).equals(actual.get(i)));

    }
    public static void main(String[]a) {
        N one=new N("A"),l=new N("A");
        l.l=new N("B");
        N r=new N("A");
        r.r=new N("B");
        N c=new N("A");
        c.l=new N("B");
        c.r=new N("C");
        test("empty",null,List.of(List.of(),List.of(),List.of(),List.of()));
        test("single",one,List.of(List.of("A"),List.of("A"),List.of("A"),List.of("A")));
        test("only-left",l,List.of(List.of("A","B"),List.of("B","A"),List.of("B","A"),List.of("A","B")));
        test("only-right",r,List.of(List.of("A","B"),List.of("A","B"),List.of("B","A"),List.of("A","B")));
        test("complete",c,List.of(List.of("A","B","C"),List.of("B","A","C"),List.of("B","C","A"),List.of("A","B","C")));

    }

}

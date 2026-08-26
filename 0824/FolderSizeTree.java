public class FolderSizeTree  {
    static class FolderNode {
        String name;
        int ownSize;
        FolderNode l,r;
        FolderNode(String n,int s) {
            name=n;
            ownSize=Math.max(0,s);

        }

    }
    static int total(FolderNode n) {
        return n==null?0:n.ownSize+total(n.l)+total(n.r);

    }
    static FolderNode largest(FolderNode n) {
        if(n==null)return null;
        FolderNode best=n,l=largest(n.l),r=largest(n.r);
        if(l!=null&&total(l)>total(best))best=l;
        if(r!=null&&total(r)>total(best))best=r;
        return best;

    }
    static void leaf(FolderNode n) {
        if(n==null)return;
        if(n.l==null&&n.r==null)System.out.print(n.name+" ");
        leaf(n.l);
        leaf(n.r);

    }
    public static void main(String[]a) {
        FolderNode r=new FolderNode("root",5);
        r.l=new FolderNode("docs",10);
        r.r=new FolderNode("media",20);
        r.r.l=new FolderNode("photo",50);
        FolderNode m=largest(r);
        System.out.print("total="+total(r)+" largest="+m.name+" "+total(m)+" leaves=");
        leaf(r);

    }

}

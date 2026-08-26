import java.util.*;

class BstCore  {
     static class N  {
         int k,c=1;
         N l,r;
         N(int k) {
            this.k=k;
            
        }
         
    }
     N root;
    
 boolean add(int k) {
        if(root==null) {
            root=new N(k);
            return true;
            
        }
        N n=root;
        for(;;) {
            if(k==n.k)return false;
            if(k<n.k) {
                if(n.l==null) {
                    n.l=new N(k);
                    return true;
                    
                }
                n=n.l;
                
            }
            else {
                if(n.r==null) {
                    n.r=new N(k);
                    return true;
                    
                }
                n=n.r;
                
            }
            
        }
        
    }
    
 boolean has(int k) {
        return find(k)!=null;
        
    }
     N find(int k) {
        N n=root;
        while(n!=null) {
            if(k==n.k)return n;
            n=k<n.k?n.l:n.r;
            
        }
        return null;
        
    }
    
 boolean remove(int k) {
        if(!has(k))return false;
        root=del(root,k);
        return true;
        
    }
     N del(N n,int k) {
        if(n==null)return null;
        if(k<n.k)n.l=del(n.l,k);
        else if(k>n.k)n.r=del(n.r,k);
        else {
            if(n.l==null)return n.r;
            if(n.r==null)return n.l;
            N s=n.r;
            while(s.l!=null)s=s.l;
            n.k=s.k;
            n.r=del(n.r,s.k);
            
        }
        return n;
        
    }
    
 int size() {
        return size(root);
        
    }
    int size(N n) {
        return n==null?0:1+size(n.l)+size(n.r);
        
    }
    int h() {
        return h(root);
        
    }
    int h(N n) {
        return n==null?-1:1+Math.max(h(n.l),h(n.r));
        
    }
    boolean valid() {
        return valid(root,Long.MIN_VALUE,Long.MAX_VALUE);
        
    }
    boolean valid(N n,long a,long b) {
        return n==null||(n.k>a&&n.k<b&&valid(n.l,a,n.k)&&valid(n.r,n.k,b));
        
    }
    List<Integer> in() {
        List<Integer>x=new ArrayList<>();
        in(root,x);
        return x;
        
    }
    void in(N n,List<Integer>x) {
        if(n!=null) {
            in(n.l,x);
            x.add(n.k);
            in(n.r,x);
            
        }
        
    }
     
}


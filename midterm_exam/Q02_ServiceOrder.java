import java.util.*;

public class Q02_ServiceOrder  {
    public static class LineItem {
        private final String name;
        private final int unitPrice,quantity;
        public LineItem(String n,int p,int q) {
            name=n;
            unitPrice=p;
            quantity=q;
            
        }
        public String getName() {
            return name;
            
        }
        public int getUnitPrice() {
            return unitPrice;
            
        }
        public int getQuantity() {
            return quantity;
            
        }
        public int subtotal() {
            return unitPrice*quantity;
            
        }
        
    }
    private final String orderId;
    private final List<LineItem> items=new ArrayList<>();
    public Q02_ServiceOrder(String id) {
        if(id==null||id.isBlank())throw new IllegalArgumentException();
        orderId=id;
        
    }
    public boolean addItem(String n,int p,int q) {
        if(n==null||n.isBlank()||p<0||q<=0)return false;
        items.add(new LineItem(n,p,q));
        return true;
        
    }
    public int itemCount() {
        return items.size();
        
    }
    public int totalAmount() {
        int s=0;
        for(LineItem x:items)s+=x.subtotal();
        return s;
        
    }
    public String largestItemName() {
        LineItem b=null;
        for(LineItem x:items)if(b==null||x.subtotal()>b.subtotal())b=x;
        return b==null?"":b.name;
        
    }
    public List<String> itemSummaries() {
        List<String>r=new ArrayList<>();
        for(LineItem x:items)r.add(x.name+":"+x.subtotal());
        return r;
        
    }
    
}


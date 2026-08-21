public class CustomerOrderSystem {
    static class Customer {final String id,name;Customer(String id,String name){this.id=id;this.name=name;}}
    static class OrderItem {final String name;final int price,quantity;OrderItem(String name,int price,int quantity){this.name=name;this.price=Math.max(0,price);this.quantity=Math.max(0,quantity);}int subtotal(){return price*quantity;}}
    static class CustomerOrder {final String id;final Customer customer;final OrderItem[] items;int count;CustomerOrder(String id,Customer c,int cap){this.id=id;customer=c;items=new OrderItem[Math.max(1,cap)];}boolean add(OrderItem item){if(item==null||count==items.length)return false;items[count++]=item;return true;}int total(){int sum=0;for(int i=0;i<count;i++)sum+=items[i].subtotal();return sum;}void summary(){System.out.println(id+" customer="+customer.id+" "+customer.name+" items="+count+" total="+total());}}
    public static void main(String[] args){CustomerOrder o=new CustomerOrder("O1",new Customer("C1","Amy"),2);o.add(new OrderItem("Book",300,2));o.add(new OrderItem("Pen",20,3));o.summary();}
}

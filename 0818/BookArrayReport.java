public class BookArrayReport {
    static class Book {final String id,title;final int price,stock;Book(String id,String title,int price,int stock){this.id=id;this.title=title;this.price=Math.max(0,price);this.stock=Math.max(0,stock);}public String toString(){return id+" "+title+" price="+price+" stock="+stock;}}
    public static void main(String[] args){Book[] books={new Book("B1","Java",700,5),new Book("B2","Tree",900,2),new Book("B3","Graph",800,3),new Book("B4","Heap",600,10)};int value=0;Book highest=books[0];for(Book b:books){System.out.println(b);value+=b.price*b.stock;if(b.price>highest.price)highest=b;if(b.stock<=3)System.out.println("low stock="+b.title);}System.out.println("value="+value+", highest="+highest);}
}

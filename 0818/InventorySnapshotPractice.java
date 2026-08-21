import java.util.Arrays;
public class InventorySnapshotPractice {
    static final class InventorySnapshot {private final String warehouseId;private final int[] quantities;InventorySnapshot(String id,int[] values){warehouseId=id==null?"Unknown":id;quantities=values==null?new int[0]:Arrays.copyOf(values,values.length);}int[] getQuantities(){return Arrays.copyOf(quantities,quantities.length);}int totalQuantity(){int sum=0;for(int n:quantities)sum+=n;return sum;}int outOfStockCount(){int count=0;for(int n:quantities)if(n==0)count++;return count;}}
    public static void main(String[] args){int[] source={5,0,3,0};InventorySnapshot s=new InventorySnapshot("W1",source);source[0]=99;int[] copy=s.getQuantities();copy[2]=99;System.out.println("total="+s.totalQuantity()+", out="+s.outOfStockCount()+", saved="+Arrays.toString(s.getQuantities()));System.out.println("null length="+new InventorySnapshot("W2",null).getQuantities().length);}
}

public class RecursiveArrayStatistics  {
    static void valid(int[] a) {
        if(a==null||a.length==0)throw new IllegalArgumentException("empty");

    }
    static int maximum(int[]a) {
        valid(a);
        return max(a,0);

    }
    static int max(int[]a,int i) {
        return i==a.length-1?a[i]:Math.max(a[i],max(a,i+1));

    }
    static int minimum(int[]a) {
        valid(a);
        return min(a,0);

    }
    static int min(int[]a,int i) {
        return i==a.length-1?a[i]:Math.min(a[i],min(a,i+1));

    }
    static int countAbove(int[]a,int x) {
        valid(a);
        return above(a,0,x);

    }
    static int above(int[]a,int i,int x) {
        return i==a.length?0:(a[i]>x?1:0)+above(a,i+1,x);

    }
    public static void main(String[]x) {
        int[]a= {
            4,9,2,7
        }
        ;
        System.out.println(maximum(a)+" "+minimum(a)+" "+countAbove(a,5));
        try {
            maximum(new int[0]);

        }
        catch(IllegalArgumentException e) {
            System.out.println("empty handled");

        }

    }

}

public class RecursiveDigitReport  {
    static long abs(long n) {
        return n<0?-n:n;

    }
    static int digitSum(long n) {
        n=abs(n);
        return n<10?(int)n:(int)(n%10)+digitSum(n/10);

    }
    static int digitCount(long n) {
        n=abs(n);
        return n<10?1:1+digitCount(n/10);

    }
    static int countDigit(long n,int d) {
        n=abs(n);
        if(n<10)return n==d?1:0;
        return (n%10==d?1:0)+countDigit(n/10,d);

    }
    public static void main(String[]a) {
        for(long n:new long[] {
            50205,0,-731
        }
        )System.out.println(n+" sum="+digitSum(n)+" count="+digitCount(n)+" zeros="+countDigit(n,0));

    }

}

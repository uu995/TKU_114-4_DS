public class RecursiveTextTools  {
    static String reverse(String s) {
        return s==null?null:s.length()<2?s:reverse(s.substring(1))+s.charAt(0);

    }
    static boolean isPalindrome(String s) {
        if(s==null)return false;
        s=s.replaceAll("\\s+","").toLowerCase();
        return pal(s,0,s.length()-1);

    }
    static boolean pal(String s,int l,int r) {
        return l>=r||(s.charAt(l)==s.charAt(r)&&pal(s,l+1,r-1));

    }
    static int countCharacter(String s,char c) {
        return s==null||s.isEmpty()?0:(s.charAt(0)==c?1:0)+countCharacter(s.substring(1),c);

    }
    public static void main(String[]a) {
        for(String s:new String[] {
            "","a","Level","Java"
        }
        )System.out.println(s+" reverse="+reverse(s)+" palindrome="+isPalindrome(s));

    }

}

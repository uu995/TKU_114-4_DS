import java.util.Objects;
public class MemberEqualityPractice {
    static class LibraryMember {final String memberId,name,email;LibraryMember(String id,String name,String email){memberId=id;this.name=name;this.email=email;}public String toString(){return memberId+" "+name+" "+email;}public boolean equals(Object other){return other instanceof LibraryMember m&&Objects.equals(memberId,m.memberId);}public int hashCode(){return Objects.hash(memberId);}}
    public static void main(String[] args){LibraryMember a=new LibraryMember("M1","Amy","a@x"),b=new LibraryMember("M1","Amy","other@x");System.out.println(a);System.out.println("== "+(a==b));System.out.println("equals "+a.equals(b));System.out.println("null "+a.equals(null));}
}

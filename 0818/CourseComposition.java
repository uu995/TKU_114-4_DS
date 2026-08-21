public class CourseComposition {
    static class Instructor {final String id,name;Instructor(String id,String name){this.id=id;this.name=name;}String label(){return id+" "+name;}}
    static class Course {final String code,title;final Instructor instructor;Course(String code,String title,Instructor instructor){this.code=code;this.title=title;this.instructor=instructor;}String summary(){return code+" "+title+" | "+(instructor==null?"Unknown":instructor.label());}}
    public static void main(String[] args){Instructor teacher=new Instructor("I01","Amy");System.out.println(new Course("DS101","Data Structures",teacher).summary());System.out.println(new Course("JAVA101","Java",teacher).summary());}
}

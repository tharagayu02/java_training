public class Student1 {
    String Name;
    int rollno;
    int mark;
    public void studentname(){
        System.out.println(Name);
    }
    public void rollno(){
        System.out.println(rollno);
    }
    public void mark(){
        System.out.println(mark);
    }
    public static void main(String args[]){
        Student1 s1=new Student1();
        s1.Name="Thara";
        s1.rollno=108;
        s1.mark=92;
        s1.studentname();
        s1.rollno();
        s1.mark();
    }
}

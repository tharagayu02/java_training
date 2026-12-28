interface Student{
    void student();
    private void student1(){
        System.out.println("Name of the student1 is Steve");
    }
}
interface Teacher{
    void teacher();
    private void teacher1(){
        System.out.println("Name of the teacher1 is James");
    }
}
class Person implements Student,Teacher{
    public void student(){
        System.out.println("This is a student.");
    }
    public void teacher(){
        System.out.println("This is a Teacher.");
    }
}
public class InnerPerson {
    public static void main(String[] args){
        Person obj=new Person();
        obj.teacher();
        obj.student();
    }
    
}

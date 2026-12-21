class Student{
    private int marks;
    private String name;
    void setName(String name){
        this.name=name;
    }
    void setMarks(int marks){
        this.marks=marks;
    }
    String getName(){
        return name;
    }
    int getMarks(){
        return marks;
    }
}
public class Credit extends Student {
    public static void main(String[] args){
        Student obj=new Student();
        obj.setName("Thara");
        obj.setMarks(98);
        System.out.println(obj.getName());
        System.out.println(obj.getMarks());
    }
}
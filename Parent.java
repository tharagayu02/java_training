import java.util.Scanner;
class Person{
    String name;
    int age; 
    Person(String name,int age){
        this.name=name;
        this.age=age;
    }
    void displayDetails(){
        System.out.println(name);
        System.out.println(age);
    }
}
class Student extends Person{
    int rollNo;
    int mark1;
    int mark2;
    int mark3;
    Student(int rollNo,int mark1,int mark2,int mark3,String name, int age){
        super(name,age);
        this.rollNo=rollNo;
        this.mark1=mark1;
        this.mark2=mark2;
        this.mark3=mark3;
        
    }
    void displayDetails(){
        super.displayDetails();
        System.out.println(rollNo);
    }
    
    int displayTotal(){
        return mark1+mark2+mark3;
    }
    double calculateAverage(){
        return (mark1+mark2+mark3)/3.0;
    }
}
class Main{
    public static void main(String[] args){
        Scanner s =new Scanner(System.in);
        String name=s.next();
        int age=s.nextInt();
        int rollNo=s.nextInt();
        int mark1=s.nextInt();
        int mark2=s.nextInt();
        int mark3=s.nextInt();
        Student obj=new Student(rollNo,mark1,mark2,mark3,name,age);
        obj.displayDetails();
        System.out.println("Total: "+obj.displayTotal());
        System.out.println("Average: "+obj.calculateAverage());
        if(obj.calculateAverage()>=90){
            System.out.println("A");
        }else if(obj.calculateAverage()>=75 && obj.calculateAverage()<=89){
            System.out.println("B");
        }else if(obj.calculateAverage()>=50 && obj.calculateAverage()<=74){
            System.out.println("C");
        }else{
            System.out.println("Fail");
        }
    }
}

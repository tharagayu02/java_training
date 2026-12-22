package Inheritance;
class Employee{
    String EmpName;
    int EmpId;
    int Salary;
    void display(){
        System.out.println("Employee name: "+EmpName+" Employee ID: "+EmpId+"Employee Salary: "+Salary);
    }
}
class Developer extends Employee{
    void show(){
        System.out.println("In developer");
    } 
}
class Manager extends Developer{
    //method overriding
    void show(){
        System.out.println("In manager");
    }   
}
public class Inheritance {
    public static void main(String args[]){
        Employee e=new Employee();
        Developer d=new Developer();
        Manager m=new Manager();
        e.EmpName="Sara";
        e.EmpId=108;
        e.Salary=2000000;
        d.EmpName="Iroha";
        d.EmpId=109;
        d.Salary=200000;
        e.display();
        d.display();
        d.show();
        m.show();
    }
}

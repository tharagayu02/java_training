import java.util.Scanner;
class Employee{
    String name;
    int employeeid;
    int salary;
    Employee(String name,int employeeid,int salary){
        this.name=name;
        this.employeeid=employeeid;
        this.salary=salary;
    }
    void display(){
        System.out.println("Employee name = "+name);
        System.out.println("Employee ID = "+employeeid);
        System.out.println("Employee salary = "+salary);
    }
}
class Manager extends Employee{
    int bonus;
    Manager(String name,int employeeid,int salary,int bonus){
        super(name,employeeid,salary);
        this.bonus=bonus;
    }
    int calculateTotalSalary() {
        return bonus+super.salary;
    }
}
public class Inherit{
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        String name=s.nextLine();
        int employeeid=s.nextInt();
        int salary=s.nextInt();
        int bonus=s.nextInt();
        Manager obj1=new Manager(name,employeeid,salary,bonus);
        obj1.display();
        System.out.println(obj1.bonus);
        System.out.println(obj1.calculateTotalSalary());
    }
}
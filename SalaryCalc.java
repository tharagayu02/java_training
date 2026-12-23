import java.util.Scanner;
abstract class Employee{
    String employeeName;
    abstract void calculateSalary();
    Employee(String employeeName){
        this.employeeName=employeeName;
    }
}
class FullTimeEmployee extends Employee{
    int basicSalary;
    int bonus;
    FullTimeEmployee(String employeeName,int basicSalary,int bonus){
        super(employeeName);
        this.basicSalary=basicSalary;
        this.bonus=bonus;
    }
    @Override
    void calculateSalary(){
        System.out.println(employeeName);
        System.out.println("Employee Type: Full Time");
        System.out.println((double)basicSalary+bonus);
    }
}
class PartTimeEmployee extends Employee{
    int hoursWorked;
    int hourlyRate;
    PartTimeEmployee(String employeeName,int hoursWorked,int hourlyRate){
        super(employeeName);
        this.hoursWorked=hoursWorked;
        this.hourlyRate=hourlyRate;
    }
    @Override
    void calculateSalary(){
        System.out.println(employeeName);
        System.out.println("Employee Type: Part Time");
        System.out.println((double)hoursWorked*hourlyRate);
    }
}
public class SalaryCalc{
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        String employeeName=s.next();
        int basicSalary=s.nextInt();
        int bonus=s.nextInt();
        int hoursWorked=s.nextInt();
        int hourlyRate=s.nextInt();
        Employee a=new FullTimeEmployee(employeeName,basicSalary,bonus);
        Employee b=new PartTimeEmployee(employeeName,hoursWorked,hourlyRate);
        a.calculateSalary();
        b.calculateSalary();
    }
}
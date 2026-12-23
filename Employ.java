import java.util.Scanner;
abstract class Employee {
    abstract double CalculateBonus(int salary);
        
}
class Manager extends Employee{
    double bonus;
    @Override
    double CalculateBonus(int salary){
        bonus=salary*(0.15);
        return bonus;
    } 
}
public class Employ {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int salary=s.nextInt();
        Manager m=new Manager();
        System.out.println("Bonus amount: "+m.CalculateBonus(salary));
        System.out.println("Total amount: "+(salary+m.CalculateBonus(salary)));
        s.close();
    }
}


import java.util.Scanner;
public class Employee {
    public int[] salary=new int[5];
    String[] name=new String[5];
    Employee(){
        Scanner s=new Scanner(System.in);
        for(int i=0;i<salary.length;i++){
            System.out.println("Enter the name and salary of employee "+(i+1)+" :");
            name[i]=s.next();
            salary[i]=s.nextInt();
        }
        s.close();
        System.out.println("The highest salary is: "+ this.highsalary(salary));
    }
    public int highsalary(int[] salary){
        int max=0;
        for(int i=0;i<salary.length;i++){
            if(salary[i]>max){
                max=salary[i];
            }
        }
        return max;
    }
    public static void main(String[] args){
        new Employee();  
    }
}

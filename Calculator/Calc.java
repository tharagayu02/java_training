import java.util.Scanner;
class Simple extends AdvanceCalculator{
    public static void display(){
        System.out.println("Choose an operation to perform:");
        System.out.println("ADDITION(+)");
        System.out.println("SUBTRACTION(-)");
        System.out.println("MULTIPLICATION(*)");
        System.out.println("DIVITION(/)");
        System.out.println("EXPONENTIATION(^)");

    }
    public int add(int a,int b){
        return a+b;
    }
    public int sub(int a,int b){
        return a-b;
    }
    public int mul(int a,int b){
        return a*b;
    }
    public int div(int a,int b){
        return a/b;
    }
}
public class Calc{
    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
        Simple obj=new Simple();
        obj.display();
        char op=s.next().charAt(0);
        System.out.println("Enter num1:");
        int num1=s.nextInt();
        System.out.println("Enter num2:");
        int num2=s.nextInt();
        double result = 0;
        if(op=='+'){
            result=obj.add(num1,num2);
        }else if(op=='-'){
            result=obj.sub(num1,num2);
        }else if(op=='*'){
            result=obj.mul(num1,num2);
        }else if(op=='/'){
            result=obj.div(num1,num2);
        }else if(op=='^'){
            result=obj.exponent(num1,num2);
        }else {
            System.out.println("Invalid operator!");
            return;
        }
        System.out.println("Result: "+result);
        s.close();
    }
}

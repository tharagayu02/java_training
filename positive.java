import java.util.Scanner;
public class positive {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter any integer:");
        int number=s.nextInt();
        if(number>0){
            System.out.println("Positive");
        }
        else{
            System.out.println("Negative");
        }



        System.out.println("Enter natural numbers:");
        int num=s.nextInt();
        String result=(num%2==0)?"Even":"Odd";
        System.out.println(result);


        System.out.println("Enter 1st number:");
        int num1=s.nextInt();
        System.out.println("Enter 2nd number:");
        int num2=s.nextInt();
        if(num1>num2){
            System.out.println("1st number is greater");
        }
        else{
            System.out.println("2nd number is greater");
        }

        System.out.println("Enter the age:");
        int age=s.nextInt();
        System.out.println("Enter your citizenship status:");
        String status=s.nextLine();
        if(age>=18){
            if(status.equals("Indian")){
                System.out.println("You are citizen of India,You are eligible for voting");
            }
            else{
                System.out.println("You are not a citizen of India,You are not eligible for voting");
            }
        }
        else{
            System.out.println("Not eligible");
        }

        

        if(!(num>num1 && num>num2)){
            if(num1>num2){
                System.out.println(num1+" is greater");
            }
            else{
                System.out.println(num2+" is greater");
            }
        }
        else{
            System.out.println(num+" is greater");
        }


        System.out.println("Enter the year:");
        int year=s.nextInt();
        if((year%4==0 && year%100!=0) || year%400==0){
            System.out.println("Leap year");
        }
        else{
            System.out.println("not a leap year");
        }
        s.close();
        }
        
    }     


import java.util.Scanner;
public class Vote {
    public static void main(String1 args[]){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter your citizenship status:");
        String status=s.nextLine();
        s.nextLine();
        System.out.println("Enter the age:");
        int age=s.nextInt();   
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
        s.close();
    }
}

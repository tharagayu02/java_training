import java.util.Scanner;
public class SwitchCase {
    public static void main(String[] args){
        Scanner s= new Scanner(System.in);
        int n=s.nextInt();
        switch(n){
            case 1:
                System.out.println("Withdraw");
                break;
            case 2:
                System.out.println("check balance");
                break;
            case 3:
                System.out.println("statement");
                break;
            default:
                System.out.println("no option available");
        }

        System.out.println("enter a:");
        int a=s.nextInt();
        System.out.println("enter b:");
        int b=s.nextInt();
        int result= (a>b) ? a:b;
        System.out.println(result);
        s.close();
    }
}

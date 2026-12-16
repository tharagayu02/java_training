import java.util.Scanner;
public class Unit {
    public static void main(String1[] args){
        Scanner s=new Scanner(System.in);
        System.out.println("Enter the units:");
        int units=s.nextInt();
        double bill;
        if(units<=100){
            bill=units*1.5;
            System.out.println(bill);
        }
        else if(units<=200){
            bill=units*2.5;
            System.out.println(bill);
        }
        else if(units<=300){
            bill=units*3.5;
            System.out.println(bill);
        }
        else{
            bill=units*4;
            System.out.println(bill);
        }
        s.close();
    }
}

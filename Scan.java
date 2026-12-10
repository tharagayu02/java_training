import java.util.Scanner;
public class Scan {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        System.out.println("Enter your favorite food:");
        String food=s.nextLine();
        System.out.println(food);
        int num=s.nextInt();
        double num1=s.nextDouble();
        float num2=s.nextFloat();
        boolean n=s.nextBoolean();
        byte num3=s.nextByte();
        short num4=s.nextShort();
        long num5=s.nextLong();
        System.out.println(num);
        System.out.println(num1);
        System.out.println(num2);
        System.out.println(n);
        System.out.println(num3);
        System.out.println(num4);
        System.out.println(num5);
        s.close();
    }
}

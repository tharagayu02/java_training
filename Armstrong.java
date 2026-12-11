import java.util.Scanner;
public class Armstrong {
    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
        int n = s.nextInt();
        int temp=n;
        int sum=0;
        int original=temp;
        int count=0;
        while(original!=0){
            count++;
            original/=10;
        }
        while(temp!=0){
            if(n<0){
                break;
            }
            int digit=temp%10;
            sum+=Math.pow(digit,count);
            temp/=10;
        }
        if(sum==n){
            System.out.println("Armstrong Number");
        }else{
            System.out.println("Not a Armstrong Number");
        }
        s.close();
    }
}

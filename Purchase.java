import java.util.Scanner;

public class Purchase {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        double dis_amount;
        double total_bill;
        System.out.println("Purchase amount:");
        int amount= s.nextInt();
        s.nextLine();
        System.out.println("Membership:");
        String membership=s.nextLine();
        if(amount>=5000){
            if(membership.equals("Premium")){
                dis_amount=(amount*(0.2));
                total_bill = amount-(amount*(0.2));
                System.out.println("Total bill "+ total_bill);
                System.out.println("disount amount "+ dis_amount);
            }
            else if(membership.equals("Regular")){
                dis_amount=amount*(0.1);
                total_bill = amount-(amount*(0.1));
                System.out.println("Total bill "+ total_bill);
                System.out.println("disount amount "+ dis_amount);
            }
        }
        else if(amount>=2000){
            dis_amount=amount*(0.05);
            total_bill = amount-(amount*(0.05));
            System.out.println("Total bill "+ total_bill);
            System.out.println("disount amount "+ dis_amount);
        }
        else{
            System.out.println("No discount");
        }
        s.close();
}
}

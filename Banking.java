import java.util.Scanner;
class Main{
    private double balance;
    public double getBalance(){
        return balance;
    }
    public void setBalance(int amount){
        balance=amount;
    }
    public double deposit(int damount){
        balance+=damount;
        return balance;
    }
    public double withdraw(int wamount){
        if(balance>wamount){
            balance-=wamount;
        }
        return balance;
    }
}
class Banking{
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int amount=s.nextInt();
        int damount=s.nextInt();
        int wamount=s.nextInt();
        Main obj=new Main();
        obj.setBalance(amount);
        System.out.printf("Deposited amount: %.2f\n",obj.deposit(damount));
        if(wamount>obj.getBalance()){
            System.out.println("Insufficient funds");
        }else{
            System.out.printf("Withdrawn amount: %.2f\n",obj.withdraw(wamount));
        }
    }
}
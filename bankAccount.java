class bankAccount{
    //private variable - data hiding
    private double balance;
    // method to deposit
    public void deposit(double amount){
        if(amount>0){
            balance+=amount;
            System.out.println("Amount deposited: "+amount);
        }else{
            System.out.println("Invalid amount");
        }
    }
    //method to withdraw
    public void withdraw(double amount){
        if(amount>0 && amount<=balance){
            balance-=amount;
            System.out.println("Amount withdrawn: "+amount);
        }else{
            System.out.println("Insufficient balance or invalid amount");
        }
    }
    //method to disp[lay balance
    public void displayBalance(){
        System.out.println("Your balance: "+balance);
    }
    //main method
    public static void main(String[] args) {
        bankAccount b1=new bankAccount();
        b1.deposit(50000);
        b1.withdraw(34000);
        b1.displayBalance();   
    }
}

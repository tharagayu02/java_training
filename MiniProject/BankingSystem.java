package MiniProject;
import java.util.Scanner;
class BankAccount {
    private String accountHolderName;
    private String accountNumber;
    private double balance;
    public BankAccount(String accountHolderName, String accountNumber, double initialBalance) {
        this.accountHolderName = accountHolderName;
        this.accountNumber = accountNumber;
        if (initialBalance >= 0) {
            this.balance = initialBalance;
        } else {
            this.balance = 0;
            System.out.println("Initial balance cannot be negative. Set to ₹0.0");
        }
    }
    public String getAccountHolderName() {
        return accountHolderName;
    }
    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }
    public String getAccountNumber() {
        return accountNumber;
    }
    public double getBalance() {
        return balance;
    }
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Successfully deposited: ₹" + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Successfully withdrew: ₹" + amount);
        } else if (amount > balance) {
            System.out.println("Insufficient balance!");
        } else {
            System.out.println("Invalid withdrawal amount.");
        }
    }
    public void displayAccountDetails() {
        System.out.println("Holder Name    : " + accountHolderName);
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Current Balance: ₹" + balance);
    }
}
public class BankingSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BankAccount account1 = new BankAccount("Aarav Sharma", "ACC1001", 5000.0);
        int choice;
        do {
            System.out.println("Banking Management System");
            System.out.println("1. Display Account Details");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Update Account Holder Name");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    account1.displayAccountDetails();
                    break;
                case 2:
                    System.out.print("Enter amount to deposit: ₹");
                    double depAmount = scanner.nextDouble();
                    account1.deposit(depAmount);
                    break;
                case 3:
                    System.out.print("Enter amount to withdraw: ₹");
                    double withAmount = scanner.nextDouble();
                    account1.withdraw(withAmount);
                    break;
                case 4:
                    System.out.print("Enter new account holder name: ");
                    String newName = scanner.nextLine();
                    account1.setAccountHolderName(newName);
                    System.out.println("Name updated to: " + account1.getAccountHolderName()); // Using Getter
                    break;
                case 5:
                    System.out.println("Thank you for using our banking system!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 5);

        scanner.close();
    }
}

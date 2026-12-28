// public class Exception {
//     public static void main(String[] args){
//         int i=18;
//         int j=0;
//         int[] arr={1,2,3};
//         try{
//             System.out.println(arr[4]);
//             int result=i/j;
//             System.out.println(result);
//         }
//         catch(ArithmeticException e){
//             System.out.println("Division cannot be done "+ e);
//         }
//         catch(IndexOutOfBoundsException e){
//             System.out.println("Accessing cannot be done "+ e);
//         }
//         System.out.println(j);
//     }
// }

// import java.util.InputMismatchException;
import java.util.Scanner;
// import java.lang.Exception;
// public class VotingCheck {
//     static void checkAge(int age) throws Exception{
//         if (age < 18) {
//             throw new Exception("Not eligible to vote (Age must be 18+).");
//         }
//         System.out.println("Eligible to vote!");
//     }

//     public static void main(String[] args) {
//         try {
//             checkAge(15);
//         } catch (Exception e) {
//             System.out.println(e.getMessage());
//         }
//         System.out.println(2+2);
//     }
// }
//     public static void main(String[] args){

//         Scanner s=new Scanner(System.in);
//         try{
//             int empID = s.nextInt();
//             System.out.println("Calculating salary");
//             int salary=0;
//             int bonus=0;
//             try{
//                 salary=s.nextInt();
//                 bonus=s.nextInt();
//             }catch(InputMismatchException e){
//                 System.out.println("Enter valid input");
//                 return;
//             } 
//             System.out.println("Final Salary:"+(salary+bonus));
//         }
//         catch(Exception e){
//             System.out.println("Error occured");
//         }
//     }
// }

// class InsufficientException extends Exception{
//     InsufficientException(String message){
//         super(message);
//     }
// }
// public class VotingCheck {
//     static void Checking(int wamount,int balance) throws InsufficientException{
//         if(wamount>balance || wamount<0){
//                 throw new InsufficientException("Insuffient funds");
//         }
//         System.out.println("Balance after withdrawal:"+(balance-wamount));
//     }
//     public static void main(String[] args){
//         Scanner s=new Scanner(System.in);
//         int balance=s.nextInt();
//         int wamount=s.nextInt();
//         try{
//             Checking(wamount,balance);
//         }
//         catch(InsufficientException e){
//             System.out.println("Error: "+e.getMessage()); 
//         }
//         s.close();
//     }
// }


//     public static void main(String[] args){
//         Scanner s =new Scanner(System.in);
//         String password=s.next();
//         if(password.length()>8 || password.length()<8){
//             throw new IllegalArgumentException("Password must contain 8 character.");
//         }
//         System.out.println("Password accepted");
//     }
// }

// public static void main(String[] args){
//         Scanner s=new Scanner(System.in);
//         int ProductCost=100;
//         int quantity=s.nextInt();
//         if(quantity<=0){
//             throw new IllegalArgumentException("The quantity should be greater than 0");
//         }
//         System.out.println("Total Price: "+(ProductCost*quantity));
//     }
// }
   
//     void Divide(int num1,int num2) throws Exception{
//         if(num2==0){
//             throw new Exception("NUM2 cannot be Zero");
//         }
//         System.out.println(num1/num2);
//     }
//     public static void main(String[] args){
//         Scanner s=new Scanner(System.in);
//         int num1=s.nextInt();
//         int num2=s.nextInt();
//         VotingCheck v=new VotingCheck();
//         try{
//             v.Divide(num1,num2);
//         }
//         catch(Exception e){
//             System.out.println(e.getMessage());
//         }
//         s.close();
//     }
// }

// 
// import java.util.*;
// public class VotingCheck{
//     public static void main(String[] args){
//         Scanner s=new Scanner(System.in);
//         try{
//             double price = s.nextDouble();
//             double quantity=s.nextDouble();

//             if(price<=0){
//                 throw new Exception("Price cannot be zer or negative");
//             }
//             if(quantity<0){
//                 throw new Exception("Quantity cannot be negative");
//             }
//             if(quantity==0){
//                 System.out.println("Please select at least one product!");
//             }else{
//                 System.out.println("Total amount: "+(price*quantity));
//             }
//         }
//         catch(InputMismatchException e){
//             System.out.println("Invalid input");
//         }
//         catch(Exception e){
//             System.out.println(e.getMessage());
//         }
//         s.close();
//     }
// }


/*Write a Java program to borrow books from a library. 
Total available books = 30. 
Get the number of books required from the user.
• If the requested books exceed available books, throw a custom exception named BooksNotAvailableException.
• If the requested quantity is zero or negative, throw an IllegalArgumentException.
• Otherwise, update the available book count and display the remaining books.
• Handle exceptions using try-catch.*/


import java.util.*;
import java.util.Scanner;
class BooksNotAvailableException extends RuntimeException{
    BooksNotAvailableException(String message){
        super(message);
    }
}
public class VotingCheck{
    int availableBooks=30;
    void checkBook(int booksRequired){
        if(booksRequired>availableBooks){
            throw new BooksNotAvailableException("requested books exceed available books");
        }
        if(booksRequired<=0){
            throw new IllegalArgumentException("requested quantity is zero or negative");
        }
        System.out.println("Remaining books:"+(availableBooks-booksRequired));
    }
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int booksRequired=s.nextInt();
        VotingCheck v=new VotingCheck();
        try{
            v.checkBook(booksRequired);
        }
        catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        catch(BooksNotAvailableException e){
            System.out.println(e.getMessage());
        }
    }
}
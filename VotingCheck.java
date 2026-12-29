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

class InvalidMarksException extends RuntimeException{
    InvalidMarksException(String message){
        super(message);
    }
}
public class VotingCheck {
    void checkMark(int mark) throws InvalidMarksException {
        if(mark<0 || mark>100){
            throw new InvalidMarksException("Invalid mark");
        }
        if(mark<35){
            System.out.println("Failed");
        }
        else{
            System.out.println("Passed");
        }
    }
public static void main(String[] args){
    Scanner s=new Scanner(System.in);
    int mark=s.nextInt();
    VotingCheck v=new VotingCheck();
    try{
        v.checkMark(mark);
    }
    catch(InvalidMarksException e){
        System.out.println(e.getMessage());
    }
    finally{
        s.close();
    }
  }
}
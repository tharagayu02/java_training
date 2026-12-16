import java.util.Scanner;
public class Decision {
    public static void main(String1[] args){
        Scanner s=new Scanner(System.in);
        System.out.println("Enter the mark:");
        int mark=s.nextInt();
        if(mark>90){
            System.out.println("Excellent");
        }
        else if(mark>80){
            System.out.println("Good");
        }
        else if(mark>70){
            System.out.println("Average");
        }
        else{
            System.out.println("Poor");
        }
        System.out.println("Enter the course:");
        String course=s.nextLine();
        s.nextLine();
        System.out.println("Enter the perentage:");
        double percentage=s.nextDouble();
        if(percentage>90){
            if(course.equals("AIDS")){
                System.out.println("You are eligible for scholarship");            
            }
            else{
                System.out.println("You are not eligible for scholarship");
            }
        }else{
            System.out.println("Percentage is not enough");
        }
        System.out.println("Completed");
        s.close();
    }
}

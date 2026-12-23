package MiniProject.Flight;
import java.util.Scanner;
class Flight extends Booking{
    public void place(){
        System.out.println("Coimbatore to kochi");
    }
    public void time(){
        System.out.println("6:00AM  Price:100USD");
        System.out.println("1:00PM  Price:150USD");
        System.out.println("7:00PM  Price:200USD");
    }
}
public class Search{
    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
        System.out.println("Enter the Departure location:");
        String from = s.nextLine();
        System.out.println("Enter the Destination:");
        String to = s.nextLine();
        Flight obj=new Flight();
        if(from.equals("Coimbatore") && to.equals("Kochi")){
            obj.place();
            obj.time();
            System.out.println("Choose the time:");
            String time=s.nextLine();
            System.out.println("Choose the price:");
            String price=s.nextLine(); 
            obj.payment();
            obj.bookstatus(time,price);
        }
        else{
            System.out.println("No flights");
        }
        s.close();
    }
}
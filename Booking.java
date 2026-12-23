package MiniProject.Flight;
public class Booking{
    public void payment(){
        System.out.println("Processing payment..");
    }
    public void bookstatus(String time, String price){
        System.out.println("Your payment of "+price+" is completed.");
        System.out.println("Booking is completed");
        System.out.println("Your flight is at "+time+". Thank you for your booking. Enjoy your flight journey.");
    }
}
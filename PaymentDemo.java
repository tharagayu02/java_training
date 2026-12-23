import java.util.Scanner;
abstract class Payment {
    double Price;
    abstract void paymentProcess();
    Payment(double Price){
        this.Price=Price;
    }
}
class Upipayment extends Payment{
    Upipayment(double Price){
        super(Price);
    }
    @Override
    void paymentProcess(){
        System.out.println("Payment of rupees "+Price+" is done through UPI.");
    }
}
class NetBanking extends Payment{
    NetBanking(double Price){
        super(Price);
    }
    @Override
    void paymentProcess(){
        System.out.println("Payment of rupees "+Price+" is done through Net Banking.");
    }
}
class Credit extends Payment{
    Credit(double Price){
        super(Price);
    }
    @Override
    void paymentProcess(){
        System.out.println("Payment of rupees "+Price+" is done through Credit card.");
    }
}
class PaymentDemo{
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        double Price=s.nextDouble();
        Payment p=new Upipayment(Price);
        p.paymentProcess();
        s.close();
    }
}

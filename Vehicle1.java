abstract class Vehi {
    abstract void start();
}
class Bike extends Vehi{
    @Override
    void start(){
        System.out.println("Bike starting..");
    }
}
class Car extends Vehi{
    @Override
    void start(){
        System.out.println("Car starting..");
    }
}
public class Vehicle1{
    public static void main(String[] args){
        Bike obj=new Bike();
        obj.start();
        Car obj1=new Car();
        obj1.start();
    }
}

import java.util.Scanner;
class Vehicle{
    String brand;
    int speed;
    Vehicle(String brand,int speed){
        this.brand=brand;
        this.speed=speed;
    }
    void displayDetails(){
        System.out.println(brand);
        System.out.println(speed);
    }
}
class Car extends Vehicle{
    int noOfDoors;
    Car(String brand,int speed,int n){
        super(brand,speed);
        this.noOfDoors=n;
    }
    void displayDetails(){
        System.out.println(brand);
        System.out.println(speed);
        System.out.println(noOfDoors);
    }
}
class Bike extends Vehicle{
    String bikeType;
    Bike(String brand,int speed,String bikeType){
        super(brand,speed);
        this.bikeType=bikeType;
    }
    void displayDetails(){
        System.out.println(brand);
        System.out.println(speed);
        System.out.println(bikeType);
    }
}
class Main{
    public static void main(String[] args){
        Scanner s =new Scanner(System.in);
        String carbrand=s.next();
        int carspeed=s.nextInt();
        String bikeType=s.next();
        String bikebrand=s.next();
        int noOfDoors=s.nextInt();
        int bikespeed=s.nextInt();
        Car c=new Car(carbrand,carspeed,noOfDoors);
        Bike b=new Bike(bikebrand,bikespeed,bikeType);
        c.displayDetails();
        b.displayDetails();
    }
}
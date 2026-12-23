import java.util.Scanner;
abstract class Shape{
    abstract double CalculateArea();
}
class Circle extends Shape{
    double radius;
    Circle(double radius){
        this.radius=radius;
    }
    @Override
    double CalculateArea(){
        return Math.PI*radius*radius;
    }
}
class Rectangle extends Shape{
    int length;
    int breadth;
    Rectangle(int length, int breadth){
        this.length=length;
        this.breadth=breadth;
    }
    @Override
    double CalculateArea(){
        return length*breadth;
    }
}
class Triangle extends Shape{
    int base;
    int height;
    Triangle(int base, int height){
        this.base=base;
        this.height=height;
    }
    @Override
    double CalculateArea(){
        return 0.5*base*height;
    }
}
class Area1{
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        double radius=s.nextDouble();
        int length=s.nextInt();
        int breadth=s.nextInt();
        int base=s.nextInt();
        int height=s.nextInt();
        Shape a=new Circle(radius);
        Shape b=new Rectangle(length,breadth);
        Shape c=new Triangle(base,height);
        System.out.printf("%.2f\n",a.CalculateArea());
        System.out.println(b.CalculateArea());
        System.out.println(c.CalculateArea());
    }
}
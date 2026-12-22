package Inheritance;
class Jet{
    void Brand(){
        System.out.println("SR-71");
    }
}
class SR71 extends Jet{
    void Info(){
        System.out.println("Fastest jet.");
    }
}
class Colour extends Jet{
    void colour(){
        System.out.println("Black");
    }
}
public class Heir {
    public static void main(String[] args){
        SR71 obj=new SR71();
        Colour obj1=new Colour();
        obj.Brand();
        obj.Info();
        obj1.colour();
        obj1.Brand();
    }
}

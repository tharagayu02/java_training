class A {
    public String name="parent";
    A(){
        System.out.println("In A");
    }
    void display(){
        System.out.println(name);
    }
}
class B extends A{
    public String name="child";
    B(){
        System.out.println("In B");
    }
    
    void display(){
        System.out.println(super.name);
        super.display();
    }
}
public class Super extends B{
    public static void main(String[] args){
        B obj=new B();
        System.out.println(obj.name);
        obj.display();
    }
}

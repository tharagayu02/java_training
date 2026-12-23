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
    @Override
    void display(){
        System.out.println(super.name);
        super.display();
    }
}
public class Super extends B{
    public static void main(String[] args){
        A obj=new B();
        //downcasting
        if(obj instanceof B){
            System.out.println(((B) obj).name);
        }else{
            System.out.println(obj.name);
        }
        obj.display();
    }
}

class Constructor{
    Constructor(){
        System.out.println("in Constructor");  
    }
}
class Constructor1 extends Constructor{
    Constructor1(){
        System.out.println("in Constructor1");
    }
    void show(){
        System.out.println("Demo Constructor");
    }
}
public class Constructor2{
    public static void main(String[] args){
        Constructor1 obj=new Constructor1();
        obj.show();
    }
}

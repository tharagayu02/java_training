class A{
    void show(){
        System.out.println("int A");
    }
    void display(){
        System.out.println("display A");
    }
}
class Demo extends A{
    void show(){
        System.out.println("int B");
    }
    void display(){
        System.out.println("display B");
    }
    public static void main(String[] args){
        A obj = new A();
        obj.show();
        obj.display();
        Demo obj1 = new Demo();
        obj1.show();
        obj1.display();
    }
}

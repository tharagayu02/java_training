public class ConstructorOverloading {
    String name;
    int age;
    ConstructorOverloading(){
        name="Thara";
        age=18;
    }
    ConstructorOverloading(String n){
        name=n;
        age=30;
    }
    //this keyword- refers to current object
    ConstructorOverloading(String name, int age){
        this.name=name;
        this.age=age;
    }
    void display(){
        System.out.println(name);
        System.out.println(age);
    }
    public static void main(String[] args){
        ConstructorOverloading obj=new ConstructorOverloading();
        ConstructorOverloading obj1=new ConstructorOverloading("Steve");
        ConstructorOverloading obj2=new ConstructorOverloading("Drax",37);
        obj.display();
        obj1.display();
        obj2.display();
    }  
}

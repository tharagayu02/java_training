interface Training {
    void show();
    void display();
}
interface Regular{
    void show();
    void display();
}
//Multiple Inheritance
class Main implements Training,Regular{
    public void show(){
        System.out.println("In main class");
    }
    public void display(){
        System.out.println("In display method");
    }

}
class Inter extends Main{
    public static void main(String[] args){
        Main obj=new Main();
        obj.show();
        obj.display();

        Training obj1=new Inter();
        obj1.show();
        Regular obj2=new Inter();
        obj2.display();

    }
}




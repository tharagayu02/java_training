public class Encap{
    private String name = "Thara";
    void display(){
        System.out.println("Name: "+name);
    }
    void show(Encap s){
        s.display();
    }
    void callDisplay(){
        // passing current display
        show(this);
    }
    public static void main(String[] args){
        Encap s1= new Encap ();
        s1.callDisplay();
    }
}
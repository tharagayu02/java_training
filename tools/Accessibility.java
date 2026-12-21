package tools;
import tools1.*;
public class Accessibility extends Access1 {
    public void display(){
        System.out.println("displaying in accessibility");
    }
    public static void main(String[] args) {
        Access1 obj = new Access1();
        obj.display();
    }
}

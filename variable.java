class Calculation{
    void display(int a){
        System.out.println(a);
    }
}
public class variable{
     public static void main(String[] args){
        int a=10;
        Calculation obj1 = new Calculation();
        obj1.display(a);
        a=20;
        obj1.display(a);
     }    
}

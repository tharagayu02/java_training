class C{
    private int balance=1000;
    public void show(){
        balance=3000;
        System.out.println(balance);
    }
}
public class Balance{
    public static void main(String args[]){
        C obj=new C();
        obj.show();    
    }
}


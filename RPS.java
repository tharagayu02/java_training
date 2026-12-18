import java.util.Random;
import java.util.Scanner;
public class RPS{
    public void computerchoice(int userchoice){
        Random r=new Random();
        int comchoice=r.nextInt(3)+1;
        display(comchoice,userchoice);
    }
    public void display(int comchoice,int userchoice){
        System.out.println("computer choice :"+comchoice);
        checkcondition(comchoice,userchoice);
    }
    public void checkcondition(int comchoice, int userchoice){
        if(comchoice==1 && userchoice==2){
            System.out.println("You won");
        }else if(comchoice==2 && userchoice==3){
            System.out.println("You won");
        }else if(comchoice==3 && userchoice==1){
            System.out.println("You won");
        }else if(comchoice==2 && userchoice==1){
            System.out.println("Computer won");
        }else if(comchoice==3 && userchoice==2){
            System.out.println("Computer won");
        }else if(comchoice==1 && userchoice==3){
            System.out.println("Computer won");
        }else if(comchoice==userchoice){
            System.out.println("Draw");
        }
        else{
            System.out.println("Invalid");
        }
    }
    public void startgame(){
        System.out.println("welcome");
        System.out.println("start the game");
        System.out.println("enter the choice:");
        System.out.println("1.Rock");
        System.out.println("2.Paper");
        System.out.println("3.Scissors");
        Scanner s=new Scanner(System.in);
        int userchoice=s.nextInt();
        s.close();
        computerchoice(userchoice);
    }
    public static void main(String[] args){
        RPS obj=new RPS();
        obj.startgame();    
    }
}

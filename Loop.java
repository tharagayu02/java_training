import java.util.Scanner;

public class Loop {
    public static void main(String args[]){
        //while
        int i=5;
        while(i>0){
            System.out.println(i);
            i--;
        }
        
        int k=0;
        while(k<=5){
            if(k%2==0){
                System.out.println(k);
            }
            k++;
        }
        
        int b=1;
        int sum=0;
        while(b<5){
            sum+=b;
            b++;
        }
        System.out.println(sum);

        int p=1;
        while(p<11){
            System.out.println("7 * "+p+" ="+p*7);
            p++;
        }


        //for
        Scanner scan = new Scanner(System.in);
        int marks[] = new int[5];
        System.out.print("Enter 5 marks:");
        for (int j=0;j<marks.length;j++){
            marks[j]=scan.nextInt();
        }
        System.out.print(marks[0]);
        System.out.print(" "+marks[2]);
        System.out.println(" "+marks[4]);


        int fact=1;
        for(int n=1;n<=5;n++){
            fact*=n;
        }
        System.out.println(fact);


        //do-while
        int a=1;
        do{
            System.out.println(a);
            a++;
        }while(a<8);


        int q=1;
        int sum1=0;
        do{
            sum1+=q;
            q++;
        }while(q<=5); 
        System.out.println(sum1);

        for(int w=1;w<=30;w++){
            if(w%5==0){
                continue;
            }
            System.out.println(w);
        }
    
        int choice;
        do{
            System.out.println("Groups");
            System.out.println("1.Boynextdoor");
            System.out.println("2.Enhypen");
            System.out.println("3.Cortis");
            System.out.println("4.TXT");
            System.out.println("5.ILLIT");
            System.out.println("6.LNGSHOT");
            choice=scan.nextInt();
        }while(choice>0 && choice<7);
        scan.close();
    }

}

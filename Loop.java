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


        //do-while
        int a=1;
        do{
            System.out.println(a);
            a++;
        }while(a<8);
        scan.close();
    }

}
//i don't know what is the range of each data type and what range values to put in small, long, int, float, double, 
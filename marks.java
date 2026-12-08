import java.util.Scanner;
class marks {
    public static void main(String args[]){
        Scanner scan = new Scanner(System.in);
        int marks[] = new int[5];
        for (int i=0;i<marks.length;i++){
            marks[i]=scan.nextInt();
        }
        scan.close();
        System.out.print(marks[0]);
        System.out.print(" "+marks[2]);
        System.out.print(" "+marks[4]);
    }
}

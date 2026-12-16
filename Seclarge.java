import java.util.Scanner;
public class Seclarge {
    public static void main(String1 args[]){
        Scanner s=new Scanner(System.in);
        System.out.println("No.of.rows:");
        int row=s.nextInt();
        System.out.println("No.of.cols:");
        int col=s.nextInt();
        int[][] mat=new int[row][col];
        System.out.println("Enter elements:");
        int first=mat[0][0];
        int second=mat[0][0];
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                mat[i][j]=s.nextInt();
            }
        }
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
            if(first<mat[i][j]){
                second=first;
                first=mat[i][j];
            }
        }
    }
    System.out.println(second);


    //third largest
    first=mat[0][0];
    second=mat[0][0];
    int third=mat[0][0];
    for(int i=0;i<row;i++){
        for(int j=0;j<col;j++){
            if(mat[i][j]>first){
                third=second;
                second=first;
                first=mat[i][j];
            }else if(mat[i][j]>second){
                third=second;
                second=mat[i][j];
            }
        }
    }
    System.out.println(third);
    }
}

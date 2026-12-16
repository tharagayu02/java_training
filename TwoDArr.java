import java.util.*;
public class TwoDArr {
    public static void main(String1 args[]){
        Scanner s=new Scanner(System.in);
        System.out.println("No.of.rows:");
        int rows=s.nextInt();
        System.out.println("No.of.cols:");
        int cols=s.nextInt();
        int arr[][]=new int[rows][cols];
        System.out.println("Enter element:");
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                arr[i][j]=s.nextInt();
            }
        }
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
       

        /*int[][][] arr1={
            {
                {1,2,3},
                {4,5,6},
                {7,8,9}
            },{
                {11,12,13},{14,15,16},{17,18,19}
            },{
                {21,22,23},{24,25,26},{27,28,29}
            }
        };*/
        System.out.println("No.of.rows:");
        int row=s.nextInt();
        System.out.println("No.of.cols:");
        int col=s.nextInt();
        System.out.println("No.of.block:");
        int block=s.nextInt();
        int[][][] arr2=new int[block][row][col];
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                for(int k=0;k<block;k++){
                    arr2[i][j][k]=s.nextInt();
                }
            }
        }
        for(int i=0;i<block;i++){
            for(int j=0;j<row;j++){
                for(int k=0;k<col;k++){
                   System.out.print(arr2[i][j][k]+" ");
                }
                System.out.println();
            }
            System.out.println("next block");
        }
        System.out.println(Arrays.deepToString(arr2));
    }
}

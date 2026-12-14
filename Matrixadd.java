import java.util.*;
public class Matrixadd {
    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
        System.out.println("No.of.rows:");
        int rows=s.nextInt();
        System.out.println("No.of.cols:");
        int cols=s.nextInt();
        int mat1[][]=new int[rows][cols];
        int mat2[][]=new int[rows][cols];
        int mat3[][]=new int[rows][cols];
        int mat4[][]=new int[rows][cols];
        System.out.println("Enter elements:");
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                mat1[i][j]=s.nextInt();
            }
        }
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                mat2[i][j]=s.nextInt();
            }
        }
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                mat3[i][j]=mat1[i][j]+mat2[i][j];
                mat4[i][j]=mat1[i][j]-mat2[i][j];
            }
        }
        System.out.println(Arrays.deepToString(mat3));
        System.out.println(Arrays.deepToString(mat4));



        //multiplication
        System.out.println("No.of.rows for 1st matrix:");
        int row1=s.nextInt();
        System.out.println("No.of.cols for 1st matrix:");
        int col1=s.nextInt();
        System.out.println("No.of.rows for 2nd matrix:");
        int row2=s.nextInt();
        System.out.println("No.of.cols for 2nd matrix:");
        int col2=s.nextInt();
        int mat5[][]=new int[row1][col1];
        int mat6[][]=new int[row2][col2];
        int mat7[][]=new int[row2][col2];
        if(col1==row2){
            for(int i=0;i<row1;i++){
                for(int j=0;j<col1;j++){
                    mat5[i][j]=s.nextInt();
                }
            }
            for(int i=0;i<row2;i++){
                for(int j=0;j<col2;j++){
                    mat6[i][j]=s.nextInt();
                }
            }
            for(int i=0;i<row1;i++){
                for(int j=0;j<col2;j++){
                    for(int k=0;k<col2;k++){
                        mat7[i][j]+=mat5[i][k]*mat6[k][j];
                    }
                }
            }
            System.out.println(Arrays.deepToString(mat7));
        }else{
            System.out.println("Matrix multiplication not possible");
        }
        


        //transpose
        System.out.println("No.of.rows:");
        int row3=s.nextInt();
        System.out.println("No.of.cols:");
        int col3=s.nextInt();
        int mat8[][]=new int[row3][col3];
        System.out.println("Enter elements:");
        for(int i=0;i<row3;i++){
            for(int j=0;j<col3;j++){
                mat8[i][j]=s.nextInt();
            }
        }
        for(int i=0;i<col3;i++){
            for(int j=0;j<row3;j++){
                System.out.print(mat8[j][i]+" ");
            }
            System.out.println();
        }
        s.close();
    }
}

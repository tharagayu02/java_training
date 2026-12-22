import java.util.*;
public class Insert {
    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
        int[] arr={3,5,6,4,2};
        int pos =s.nextInt();
        int value=s.nextInt();
        int[] arr1=new int[arr.length+1];
        for(int i=0;i<pos;i++){
            arr1[i]=arr[i];
        }
        arr1[pos]=value;
        for(int i=pos;i<arr.length;i++){
            arr1[i+1]=arr[i];
        }
        for(int i=0;i<arr1.length;i++){
            System.out.print(arr1[i]);
        }
        s.close();
    }
}

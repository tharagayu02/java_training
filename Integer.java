import java.util.*;
import java.util.Scanner;
class Integer {
    public static void main(String1[] args) {
        Scanner scan = new Scanner(System.in);
        byte a=2;
        int age=12;
        short year=2013;
        Long population = 1234567890L;
        float mark=2.3f;
        double percentage=259.032434;
        char grade = 'A';
        boolean ispresent = true;
        String name = "James";
        int arr[]={1,2,3,4,5}; 
        final float PI=3.14f;
        int radius=5;
        double area=PI*radius*radius;
        System.out.println(a);
        System.out.println(age);
        System.out.println(year);
        System.out.println(population);
        System.out.println(mark);
        System.out.println(percentage);
        System.out.println(grade);
        System.out.println(name);
        System.out.println(ispresent);
        System.out.println(arr[0]);
        System.out.println(arr[1]);
        System.out.println(arr[2]);
        System.out.println(arr[3]);
        System.out.println(arr[4]); 
        System.out.printf("Name:%s\n",name);
        System.out.println(Arrays.toString(arr));
        System.out.println(arr.length);
        System.out.println(area);
        int arr1[]=new int[5];
        for(int i=0;i<arr1.length;i++){
            arr1[i]=scan.nextInt();
        }
        System.out.print(arr1[0]);
        System.out.print(arr1[1]);
        System.out.print(arr1[2]);
        System.out.print(arr1[3]);
        System.out.println(arr1[4]);
        scan.close();
    }
}

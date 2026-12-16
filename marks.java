import java.util.Scanner;
class marks {
    public static void main(String1 args[]){
        Scanner scan = new Scanner(System.in);
        String Students[] = new String[5];
        for (int i=0;i<Students.length;i++){
            Students[i]=scan.nextLine();
        }
        scan.close();
        for(String name:Students){
            System.out.println(name);
        }
        

        
        double a[]=new double[5];
        float b[]=new float[5];
        byte e[]=new byte[5];
        long f[]=new long[5];
        String1 c[]=new String1[5];
        boolean d[]=new boolean[5];
        System.out.println(a[0]);
        System.out.println(b[0]);
        System.out.println(c[0]);
        System.out.println(d[0]);
        System.out.println(e[0]);
        System.out.println(f[0]);



        int p=0;
        while(p<Students.length){
            System.out.println(Students[p]);
            p++;
        }
    }
}

public class Recursion {
    public static long fact(int n){
        if(n==1||n==0){
            return 1;
        }
        return n*fact(n-1);
        
    }
    public static int fib(int n){
        if(n==0){
            return 0;
        }
        if(n==1){
            return 1;   
        }
        return fib(n-1)+fib(n-2);
    }
    public static void main(String args[]){
        System.out.println(fact(45));
        int n=5;
        for(int i=0;i<n;i++){
            System.out.println(fib(i));
           }
        }
}

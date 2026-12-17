class Fibonacci {
    static int fib(int n) {
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        return fib(n - 1) + fib(n - 2);
    }
    public static int sum(int n){
      if(n==0){
        return 0;
      }
      return (n%10)+sum(n/10);
    }
    public static void main(String[] args) {
        int sum=0;
        for(int i=0;i<=5;i++){
            sum+=fib(i);
        }    
        System.out.println(sum);
        sum(12345);
    }
}



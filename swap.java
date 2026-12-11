class swap {
    public static void main(String args[]){
        int a=5;
        int b=7;
        System.out.println("a"+" "+a);
        System.out.println("b"+" "+b);
        int c=a+b;
        a=b;
        b=c-a;
        System.out.println("a"+" "+a);
        System.out.println("b"+" "+b);
    }
}

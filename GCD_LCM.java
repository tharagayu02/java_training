class GCD_LCM{
    public static void main(String[] args){
        int a=12;
        int b=18;
        int temp1=a;
        int temp2=b;
        for(int i=0;b!=0;i++){
            int rem=a%b;
            a=b;
            b=rem;
        }
        System.out.println("GCD "+ a);
        System.out.println("LCM "+ (temp1*temp2)/a);
    }
}
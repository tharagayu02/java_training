public class operators {
    public static void main(String[] args) {
        int a=20;
        int b=10;
        long result = (long) Math.pow(a,b);
        System.out.println(result);
        String name="Java";
        String name1="Java";
        System.out.println(name==name1);
        System.out.println(name.equals(name1));
        System.out.println(a+b);
        System.out.println(a-b);
        System.out.println(a*b);
        System.out.println((double)a/b);
        System.out.println(a%b);
        int mark1=85;
        int mark2=90;
        int mark3=75;
        System.out.println(mark1>mark2);
        System.out.println(mark1<mark2);
        System.out.println(mark1>=mark3);
        System.out.println(mark1<=mark2);
        System.out.println(mark1==mark3);
        System.out.println(mark1!=mark2);
        if(mark1>mark3 && mark1>mark2){
            System.out.println(mark1);
        }
        else if(mark2>mark3){
            System.out.println(mark2);
        }
        else{
            System.out.println(mark3);
        }
        System.out.println(a+=10);
        System.out.println(a-=10);
        System.out.println(a*=10);
        System.out.println(a/=10);
        System.out.println(a%=10);
        int x=10;
        System.out.println(+x);
        System.out.println(-x);
        System.out.println(++x);
        System.out.println(x--);
        System.out.println(x++);
        System.out.println(--x);
        int y=10;
        int z=--y;
        System.out.println(y);
        System.out.println(z);
        int p=5;
        int q=p--;
        System.out.println(p);
        System.out.println(q);
    }
}

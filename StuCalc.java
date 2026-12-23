public class StuCalc {
    int CalculateTotal(int m1,int m2,int m3){
        return m1+m2+m3;
    }
    int CalculateTotal(int m1,int m2){
        return m1+m2;
    }
    public static void main(String[] args){
        StuCalc obj=new StuCalc();
        System.out.println("Total: "+obj.CalculateTotal(90,98));
        System.out.println("Average: "+(obj.CalculateTotal(90,98))/2.0);
        System.out.println("Total: "+obj.CalculateTotal(90,91,92));
        System.out.println("Average: "+(obj.CalculateTotal(90,91,92))/3.0);
    }
}

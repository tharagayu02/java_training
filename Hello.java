class Hello{
    double calculate(double x,double y){
        double total=x+y;
        return total;
    }
    public static void main(String[] args){
        double a = 2.5;
        double b = 7.66;
        Hello obj=new Hello();
        double result = obj.calculate(a,b);
        System.out.println(result);
    }
}

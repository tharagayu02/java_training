class Constructor{
    Constructor(){
        System.out.println("in Constructor");    
    }
}
class Constructor1 extends Constructor{
        Constructor1(){
            System.out.println("in Constructor1");
        }
}
class Constructor2{
    public static void main(String[] args){
        new Constructor2();
    }
}

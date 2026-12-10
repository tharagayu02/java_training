interface Training {
    void show();
}
interface Regular{
    void show();
}
class Main implements Training{
    public void show(){
        System.out.println("In main class");
    }
}
class Inter{
    public static void main(String[] args){
        Main obj=new Main();
        obj.show();
    }
}




abstract class Work {
    String Name;
    int ID;
    Work(String Name,int ID){
        this.Name=Name;
        this.ID=ID;
    } 
    abstract void Exp();
}
class Manager extends Work{
    int exp;
    Manager(String Name,int ID,int exp){
        super(Name,ID);
    }
    void Exp(){
        System.out.println(Name+"years of experience:"+exp);
    }
}
class HR extends Work{
    int exp;
    HR(String Name,int ID,int exp){
        super(Name,ID);
    }
    void Exp(){
        System.out.println(Name+"years of experience:"+exp);
    }
} 
class Work1{
    public static void main(String[] args){
        
    }
}

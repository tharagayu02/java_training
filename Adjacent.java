public class Adjacent {
    public static void main(String args[]){
        StringBuilder s=new StringBuilder();
        String a="abbaca";
        int n=a.length();
        for(int i=0;i<n;i++){
            if(s.isEmpty()){
                s.append(a.charAt(i));
            }else{
                if(s.charAt(s.length()-1)==a.charAt(i)){
                    s.deleteCharAt(s.length()-1);
                }else{
                    s.append(a.charAt(i));
                }
            }
        }
        System.out.println(s);
    }
}

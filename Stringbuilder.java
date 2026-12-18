class Stringbuilder{
    public static void main(String args[]){
        StringBuilder sb=new StringBuilder("Java python Programming");
        System.out.println(sb.append("training"));
        System.out.println(sb.insert(0,"Python"));
        System.out.println(sb.delete(0,6));
        System.out.println(sb.deleteCharAt(6));
        System.out.println(sb.replace(0,4,"c++"));
        System.out.println(sb.capacity());
        sb.setCharAt(7,'r');
        System.out.println(sb);
        System.out.println(sb.substring(6,8));
    }
}

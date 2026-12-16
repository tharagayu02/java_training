public class String1 {
    public static void main(String args[]){
        String name="Java";
        String name1=name.concat("programming");
        System.out.println(name1);
        String name2="10";
        int name3=20;
        System.out.println(name2+name3);


        //substring
        String name4="Java programming";
        System.out.println(name4.substring(3,6));
        System.out.println(name4.toUpperCase());
        System.out.println(name4.toLowerCase());
        System.out.println(name4.trim());
        System.out.println(name4.contains("a"));
        System.out.println(name4.indexOf("a"));
        System.out.println(name4.endsWith("programming"));
        System.out.println(name4.startsWith("Java"));
        System.out.println(name4.lastIndexOf("a"));

        String str="java java java";
        System.out.println(str.replace("java","python"));
        System.out.println(str.replaceFirst("java","python"));
        System.out.println(str.replaceAll("java","python"));

        String str1="Python,java,c++";
        String[] arr=str1.split(",");
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
        String str2="pyt,hon";
        String[] result=str2.split(",");
        for(int i=0;i<result.length;i++){
            System.out.println(result[i]);
        }
    }
}

public class Anagram {
    public static boolean isanagram(String s,String t){
        int[] freq=new int[26];
        int[] freq1=new int[26];
         if(s.length()!=t.length()){
            return false;
        }
        for(int i=0;i<s.length();i++){
            freq[s.charAt(i)-'a']++;
            freq1[t.charAt(i)-'a']++;
        }
        for(int i=0;i<freq.length;i++){
            if(freq[i]!=freq1[i]){
                return false;
            }
        }
        return true;
    }
    public static void main(String args[]){
        String s="anagram";
        String t="nagaram";
        System.out.println(isanagram(s,t));
    }
}

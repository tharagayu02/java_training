import java.util.*;
public class vowel {
    public static void main(String args[]){
        String s="care";
        char arr[]=s.toCharArray();
        int left=0;
        int right=arr.length-1;
        while(left<right){
            while(left<right && !isVowel(arr[left])){
                left++;
            }
            while(left<right && !isVowel(arr[right])){
                right--;
            }
            char temp=arr[left];
            arr[left]=arr[right];
            arr[right]=temp;
            left++;
            right--;
        }
        System.out.println(Arrays.toString(arr));
    }
    private static boolean isVowel(char a){
        return "aeiouAEIOU".indexOf(a)!=-1;
    }
}

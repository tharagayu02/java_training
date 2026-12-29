import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Scanner;

public class Framework {
//     public static void main(String[] args){
//         Scanner sc=new Scanner(System.in);
//         String elements=sc.nextLine();
//         String[] splittedElements=elements.split(" ");
//         ArrayList<Integer> a=new ArrayList<>();
//         boolean validNumbers=false;
//         for(String s:splittedElements){
//             try{
//                 a.add(Integer.parseInt(s));
//             }
//             catch(NumberFormatException e){
//                 validNumbers=true;
//             }
//         }
//         if(a.isEmpty()){
//             System.out.println("Average cannot be calculated");
//         }else{
//             double sum=0;
//             for(int valid:a){
//                 sum+=valid;
//             }
//             double avg=sum/a.size();
//             System.out.println("Average: "+avg);
//         }
//     }
// }


    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        LinkedList<String> movies=new LinkedList<>();
        for(int i=0;i<5;i++){
            String mov=s.nextLine();
            movies.add(mov);
        }
        System.out.println(movies);
        movies.addFirst("Swapped");
        movies.addLast("Luca");
        System.out.println(movies.peek());
        System.out.println(movies.poll());
        movies.remove("Green snake");
        System.out.println(movies.contains("Spellbound"));
        System.out.println(movies.size());
        System.out.println(movies);
    }
}
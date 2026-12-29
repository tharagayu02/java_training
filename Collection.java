import java.util.*;
public class Collection{
//     public static void main(String args[]){
//         ArrayList<String> cities=new ArrayList<>();
//         cities.add("Coimbatore");
//         cities.add("Chennai");
//         cities.add("Tiruppur");
//         cities.add("Trichy");
//         cities.add("Salem");
//         System.out.println(cities);
//         System.out.println(cities.size());
//     }
    
// }


//     public static void main(String[] args){
//         List<String> product = new ArrayList<>();
//         product.add("Rice");
//         product.add("Milk");
//         product.add("Sugar");
//         product.add("Daal");
//         product.add("Salt");
//         product.add("Ragi");
//         System.out.println(product);
//         product.set(2,"wheat");
//         System.out.println(product);
//         System.out.println(product.get(4));
//         System.out.println(product.contains("Salt"));
//         product.remove(3);
//         System.out.println(product);

//     }
// }



//     public static void main(String[] args){
//         ArrayList<Integer> salary=new ArrayList<>();
//         Scanner s=new Scanner(System.in);
//         for(int i=0;i<5;i++){
//             int sal=s.nextInt();
//             salary.add(sal);
//         }
//         System.out.println(salary);
//         System.out.println(salary.contains(25000));
//         salary.set(1,12000);
//         System.out.println(salary);
//     }
// }


    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String elements=sc.nextLine();
        String[] splittedElements=elements.split(" ");
        ArrayList<Integer> a=new ArrayList<>();
        boolean validNumbers=false;
        for(String s:splittedElements){
            try{
                a.add(Integer.parseInt(s));
            }
            catch(NumberFormatException e){
                validNumbers=true;
            }
        }
        if(a.isEmpty()){
            System.out.println("Average cannot be calculated");
        }else{
            double sum=0;
            for(int valid:a){
                sum+=valid;
            }
            double avg=sum/a.size();
            System.out.println("Average: "+avg);
        }
    }
}
import java.util.*;

// public class Framework {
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


//     public static void main(String[] args){
//         Scanner s=new Scanner(System.in);
//         LinkedList<String> movies=new LinkedList<>();
//         for(int i=0;i<5;i++){
//             String mov=s.nextLine();
//             movies.add(mov);
//         }
//         System.out.println(movies);
//         movies.addFirst("Swapped");
//         movies.addLast("Luca");
//         System.out.println(movies.peek());
//         System.out.println(movies.poll());
//         movies.remove("Green snake");
//         System.out.println(movies.contains("Spellbound"));
//         System.out.println(movies.size());
//         System.out.println(movies);
//     }
// }


//     public static void main(String[] args){
//         Stack<Integer> stack= new Stack<>();
//         stack.push(1);
//         stack.push(2);
//         stack.push(3);
//         stack.push(4);
//         stack.push(5);
//         System.out.println(stack.search(4));
//         System.out.printf("%d %d",(stack.size()-1),stack.pop());
//     }
// }

//     public static void main(String[] args){
//         ArrayList<Integer> num=new ArrayList<>();
//         num.add(1);
//         num.add(2);
//         num.add(3);
//         Iterator<Integer> itr=num.iterator();
//         while(itr.hasNext()){
//             int a=itr.next();
//             if(a==1){
//                 itr.remove();
//             }
//         }
//         System.out.println(num);
//     }
// }


//     public static void main(String[] args) {
//         ArrayList<String> subjects=new ArrayList<>();
//         subjects.add("java");
//         subjects.add("python");
//         subjects.add("C");
//         subjects.add("C++");
//         subjects.add("javaScript");
//         ListIterator<String> itr=subjects.listIterator();
//         while(itr.hasNext()){
//             String a=itr.next();
//             System.out.println(a);
//         }
//         while(itr.hasPrevious()){
//             String b=itr.previous();
//             System.out.println(b);
//         }
//         Collections.sort(subjects);
//         System.out.println(subjects);
//         Collections.sort(subjects,Collections.reverseOrder());
//         System.out.println(subjects);
//     }
// }

// class Employee implements Comparable<Employee>{
//     int id;
//     String name;
//     int salary;
//     Employee(int id,String name, int salary){
//         this.id=id;
//         this.name=name;
//         this.salary=salary;
//     }
//     public int compareTo(Employee e){
//         return this.salary-e.salary;
//     }
    
// }   
// public class Framework{
//     public static void main(String[] args){
//         ArrayList<Employee> employees=new ArrayList<>();
//         employees.add(new Employee(1,"steve",100000));
//         employees.add(new Employee(2,"Dustin",150000));
//         employees.add(new Employee(3,"Hermione",90000));
//         Collections.sort(employees);
//         for(Employee a:employees){
//             System.out.println(a.salary);
//         }
//     }
// }
  

// class Student{
//     int id;
//     String name;
//     int marks;
//     Student(int id, String name , int marks){
//         this.id = id;
//         this.name = name;
//         this.marks = marks;
//     }
// }
// class NameComparator implements Comparator<Student>{
//     public int compare(Student s1, Student s2){
//         return s1.name.compareTo(s2.name);
//     }
// }
// public class Framework{
//     public static void main(String[] args){
//             ArrayList <Student> students = new ArrayList<>();
//             students.add(new Student(101,"Priya",90));
//             students.add(new Student(102,"Divya",80));
//             students.add(new Student(103,"Adrian",95));
//             students.add(new Student(104,"Ryan",65));
//             Collections.sort(students,new NameComparator());
//             for(Student s: students){
//                 System.out.println(s.id+" "+s.name+" "+s.marks);
//             }
//     }  
// }

// public class Framework{
//     public static void main(String[] args){
//         Set<String> course=new HashSet<String>();
//         course.add(null);
//         course.add("aerodynamics");
//         course.add("flight management");
//         course.add(null);
//         course.add("propulsion systems");
//         System.out.println(course);
//         System.out.println(course.contains("propulsion systems"));
//         course.remove("aerodynamics");
//         System.out.println(course);
//         System.out.println(course.size());    
//     }
// }


public class Framework{
    public static void main(String[] args){
        HashMap<Integer,String> movies=new HashMap<>();
        movies.put(1,"abc");
        movies.put(2,"pqr");
        movies.put(3,"xyz");
        movies.put(4,"def");
        for(Map.Entry<Integer,String> entry : movies.entrySet());
           System.out.println(entry.getKey());
    }
}
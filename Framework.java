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


// public class Framework{
//     public static void main(String[] args){
//         HashMap<Integer,String> movies=new HashMap<>();
//         movies.put(1,"abc");
//         movies.put(2,"pqr");
//         movies.put(3,"xyz");
//         movies.put(4,"def");
//         for(Map.Entry<Integer,String> entry : movies.entrySet());
//            System.out.println(entry.getKey());
//     }
// }


// import java.util.HashMap;
// import java.util.LinkedHashMap;
// import java.util.Map;
// import java.util.TreeMap;

// public class EmployeeMapDemo {
//     public static void main(String[] args) {
//         Map<Integer, String> hashMap = new HashMap<>();
        
//         // Method 1: put() - Insert key-value pairs
//         hashMap.put(103, "Kiran");
//         hashMap.put(101, "Ravi");
//         hashMap.put(102, "Asha");

//         // Method 2: putIfAbsent() - Adds only if ID 101 is not already present
//         hashMap.putIfAbsent(101, "DuplicateRavi");
//         hashMap.putIfAbsent(104, "Divya");

//         // Method 3: get() - Retrieve employee name by ID
//         System.out.println("HashMap get(102): " + hashMap.get(102));

//         // Method 4: containsKey() - Check if Employee ID exists
//         System.out.println("HashMap containsKey(103): " + hashMap.containsKey(103));

//         // Method 5: remove() - Delete employee by ID
//         hashMap.remove(104);
//         System.out.println("HashMap final: " + hashMap);


//         // ==========================================
//         // 2. LinkedHashMap (Maintains Insertion Order)
//         // ==========================================
//         Map<Integer, String> linkedMap = new LinkedHashMap<>();
//         linkedMap.put(203, "Steve");
//         linkedMap.put(201, "Dustin");
//         linkedMap.put(202, "Max");

//         // Method 1: getOrDefault() - Returns fallback if ID is missing
//         System.out.println("\nLinkedHashMap getOrDefault(205): " + linkedMap.getOrDefault(205,"default"));

//         // Method 2: containsValue() - Check if Employee Name exists
//         System.out.println("LinkedHashMap containsValue('Dustin'): " + linkedMap.containsValue("Dustin"));

//         // Method 3: replace() - Update value only if key already exists
//         linkedMap.replace(202, "Maxine");

//         // Method 4: keySet() - Get all Employee IDs in insertion order
//         System.out.println("LinkedHashMap keySet: " + linkedMap.keySet());

//         // Method 5: entrySet() - Iterate through ID -> Name pairs
//         System.out.println("LinkedHashMap entries:");
//         for (Map.Entry<Integer, String> entry : linkedMap.entrySet()) {
//             System.out.println("  ID: " + entry.getKey() + " -> Name: " + entry.getValue());
//         }


//         // ==========================================
//         // 3. TreeMap (Sorted by Employee ID Ascending)
//         // ==========================================
//         TreeMap<Integer, String> treeMap = new TreeMap<>();
//         treeMap.put(304, "Arun");
//         treeMap.put(301, "Banu");
//         treeMap.put(303, "Charan");
//         treeMap.put(302, "Deepa");

//         // Method 1: firstKey() - Lowest Employee ID
//         System.out.println("\nTreeMap firstKey: " + treeMap.firstKey());

//         // Method 2: lastKey() - Highest Employee ID
//         System.out.println("TreeMap lastKey: " + treeMap.lastKey());

//         // Method 3: higherKey() - Next Employee ID strictly greater than 302
//         System.out.println("TreeMap higherKey(302): " + treeMap.higherKey(302));

//         // Method 4: lowerKey() - Previous Employee ID strictly less than 303
//         System.out.println("TreeMap lowerKey(303): " + treeMap.lowerKey(303));

//         // Method 5: descendingMap() - Reverse sorted view by Employee ID
//         System.out.println("TreeMap descendingMap: " + treeMap.descendingMap());
//     }
// }

import java.util.function.Function;
// public class Framework{
//     public static void main(String[] args){
//         List nums=new ArrayList();
//         nums.add(1);
//         nums.add("java");
//         nums.add(2);
//         System.out.println(nums);
//     }
// }

// class box<T>{
//     T value;
//     box(T Value){
//         value=Value;
//     }
//     void display(){
//         System.out.println(value);
//     }
// }
// public class Framework{
//     public static void main(String[] args){
//         box<Integer> obj1=new box<>(200);
//         box<String> obj2=new box<>("java");
//         box<Double> obj3=new box<>(20.03);
//         obj1.display();
//         obj2.display();
//         obj3.display();
//     }
// }


    // public static <T,U> void display(T value,U value1){
    //     System.out.println(value);
    //     System.out.println(value1);
    // }
    // public static void main(String[] args){
    //     display(100,21.33);
    //     display("java",100);
    //     display(20.03,false);
    //     display(true,'A');

    // }
// }


//     public static void main(String args[]){
//         BiFunction<Integer, Integer, Integer> add = (a,b)->{
//             int result=a+b;
//             return result;
//         };
//         System.out.println(add.apply(10,20));
//     }
// }



//     public static void main(String args[]){
//         ArrayList<Integer> nums= new ArrayList<>();
//         nums.add(1); 
//         nums.add(2);
//         nums.add(3);
//         nums.add(4);
//         nums.add(5);
//         nums.forEach(num -> {
//             if(num%2==0){
//                 System.out.println("Even"+num);
//             }else{
//                 System.out.println("odd");
//             }
//         });
//     }
// }

 
//     public static void main(String[] args){
//         BiFunction<Integer, Integer, Integer> mul = (a,b)->{
//             int result=a*b;
//             return result;
//         };
//         System.out.println(mul.apply(10,20));
//     }
// }


interface InnerFramework {
    int calculate(int n1);
}
public class Framework{
    public static void main(String[] args){
        InnerFramework mul = num -> num*num*num;
        System.out.println(mul.calculate(10));
    }
}



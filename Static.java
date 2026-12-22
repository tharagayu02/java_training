class Student {
    String name;
    static String collegeName;
    static int studentCount = 0;
    static {
        collegeName = "Anna University";
        System.out.println("Static Block executed: College initialized to " + collegeName);
    }
    public Student(String name) {
        this.name = name;
        studentCount++; 
    }
    static void displayTotalStudents() {
        System.out.println("College: " + collegeName + " | Total Students: " + studentCount);
    }
    void displayStudentInfo() {
        System.out.println("Student: " + name + " | College: " + collegeName);
    }
}
public class Main {
    public static void main(String[] args) {
        System.out.println("Main method started.");
        Student.displayTotalStudents();
        Student s1 = new Student("Kavya");
        Student s2 = new Student("Rohan");
        s1.displayStudentInfo();
        s2.displayStudentInfo();
        Student.displayTotalStudents();
    }
}

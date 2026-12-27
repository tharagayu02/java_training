import java.util.Scanner;
interface Billable {
    double calculateBill();
}
abstract class Person implements Billable {
    private String id;
    private String name;
    public Person(String id, String name) {
        this.id = id;
        this.name = name;
    }
    public String getId() { return id; }
    public String getName() { return name; }
    public abstract void displayDetails();
}
class InPatient extends Person {
    private int daysAdmitted;
    private double roomChargePerDay;
    public InPatient(String id, String name, int daysAdmitted, double roomChargePerDay) {
        super(id, name);
        this.daysAdmitted = daysAdmitted;
        this.roomChargePerDay = roomChargePerDay;
    }
    @Override
    public double calculateBill() {
        return (daysAdmitted * roomChargePerDay) + 500.0; 
    }
    @Override
    public void displayDetails() {
        System.out.println("In-Patient [" + getId() + "] " + getName() + " | Days: " + daysAdmitted);
    }
}
class OutPatient extends Person {
    private double consultationFee;
    public OutPatient(String id, String name, double consultationFee) {
        super(id, name);
        this.consultationFee = consultationFee;
    }
    @Override
    public double calculateBill() {
        return consultationFee;
    }
    @Override
    public void displayDetails() {
        System.out.println("Out-Patient [" + getId() + "] " + getName() + " | Consultation Only");
    }
}
public class HospitalManagement {
    static void printReceipt(Person p) {
        p.displayDetails();
        System.out.printf("Total Bill: ₹%.2f%n", p.calculateBill());
    }
    static void printReceipt(Person p, double discount) {
        p.displayDetails();
        double finalAmount = Math.max(0, p.calculateBill() - discount);
        System.out.printf("Total Bill (after ₹%.2f discount): ₹%.2f%n", discount, finalAmount);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of patients: ");
        int n = sc.nextInt();
        Person[] patients = new Person[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter type (I for InPatient, O for OutPatient), ID, Name: ");
            String type = sc.next();
            String id = sc.next();
            String name = sc.next();
            if (type.equalsIgnoreCase("I")) {
                System.out.print("Enter days admitted and room charge per day: ");
                int days = sc.nextInt();
                double charge = sc.nextDouble();
                patients[i] = new InPatient(id, name, days, charge);
            } else {
                System.out.print("Enter consultation fee: ");
                double fee = sc.nextDouble();
                patients[i] = new OutPatient(id, name, fee);
            }
        }
        System.out.print("Enter flat discount amount (0 for none): ");
        double discount = sc.nextDouble();

        System.out.println("\n--- Hospital Billing Summary ---");
        for (Person p : patients) {
            if (discount > 0) {
                printReceipt(p, discount);
            } else {
                printReceipt(p);
            }
            System.out.println("--------------------------------");
        }
        sc.close();
    }
}

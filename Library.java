import java.util.Scanner;
interface Borrowable {
    void borrowItem();
    void returnItem();
}
abstract class LibraryItem implements Borrowable {
    private String itemId;
    private String title;
    private boolean isAvailable = true;

    public LibraryItem(String itemId, String title) {
        this.itemId = itemId;
        this.title = title;
    }
    public String getItemId() { return itemId; }
    public String getTitle() { return title; }
    public boolean isAvailable() { return isAvailable; }
    public abstract double calculateLateFee(int daysLate);
    @Override
    public void borrowItem() {
        if (isAvailable) {
            isAvailable = false;
            System.out.println(title + " has been borrowed.");
        } else {
            System.out.println(title + " is already borrowed.");
        }
    }
    @Override
    public void returnItem() {
        isAvailable = true;
        System.out.println(title + " has been returned.");
    }
}
class Book extends LibraryItem {
    private String author;
    public Book(String itemId, String title, String author) {
        super(itemId, title);
        this.author = author;
    }
    @Override
    public double calculateLateFee(int daysLate) {
        return daysLate * 2.0; 
    }
}
class Magazine extends LibraryItem {
    private int issueNumber;

    public Magazine(String itemId, String title, int issueNumber) {
        super(itemId, title);
        this.issueNumber = issueNumber;
    }

    @Override
    public double calculateLateFee(int daysLate) {
        return daysLate * 1.0; 
    }
}
public class LibraryManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of library items: ");
        int n = sc.nextInt();
        LibraryItem[] items = new LibraryItem[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter type (B for Book, M for Magazine), ID, Title, and Author/IssueNo: ");
            String type = sc.next();
            String id = sc.next();
            String title = sc.next();
            if (type.equalsIgnoreCase("B")) {
                String author = sc.next();
                items[i] = new Book(id, title, author);
            } else {
                int issueNo = sc.nextInt();
                items[i] = new Magazine(id, title, issueNo);
            }
        }
        System.out.print("Enter number of late days to calculate fine: ");
        int daysLate = sc.nextInt();
        System.out.println("\n--- Library Late Fee Report ---");
        for (LibraryItem item : items) {
            item.borrowItem();
            System.out.printf("%s (%s) -> Late Fee for %d days: ₹%.2f%n",
                    item.getTitle(), item.getItemId(), daysLate, item.calculateLateFee(daysLate));
        }
        sc.close();
    }
}

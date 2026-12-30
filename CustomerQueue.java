import java.util.*;
public class CustomerQueue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList<String> queue = new LinkedList<>();

        queue.add("Arun");
        queue.add("Banu");
        queue.add("Charan");
        queue.add("Divya");
        System.out.println("Initial Queue: " + queue);

        queue.addFirst(sc.nextLine());
        System.out.println("After addFirst: " + queue);

        queue.addLast(sc.nextLine());
        System.out.println("After addLast: " + queue);

        System.out.println("First: " + queue.peekFirst() + ", Last: " + queue.peekLast());

        String served = queue.poll();
        System.out.println(served != null ? "Served: " + served : "Queue is empty.");
        System.out.println("After poll: " + queue);

        try {
            System.out.println("Removed Last: " + queue.removeLast());
            System.out.println("After removeLast: " + queue);
        } catch (NoSuchElementException e) {
            System.out.println("Queue is empty! Cannot remove last customer.");
        }

        String searchName = sc.nextLine();
        System.out.println("Contains " + searchName + ": " + queue.contains(searchName));

        System.out.println("Remaining Queue: " + queue);
        System.out.println("Is Queue Empty: " + queue.isEmpty());

        sc.close();
    }
}

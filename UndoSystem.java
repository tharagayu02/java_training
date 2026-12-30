import java.util.*;

public class UndoSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Vector<String> actions = new Vector<>();
        Stack<String> undoStack = new Stack<>();

        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            String action = sc.nextLine();
            actions.add(action);
            undoStack.push(action);
        }

        System.out.println("Recorded Actions (Vector): " + actions);

        try {
            System.out.println("Most Recent Action (peek): " + undoStack.peek());
            System.out.println("Undone Action (pop): " + undoStack.pop());
        } catch (EmptyStackException e) {
            System.out.println("Nothing to undo! Stack is empty.");
        }

        String newAction = sc.nextLine();
        undoStack.push(newAction);
        System.out.println("After push: " + undoStack);

        String searchAction = sc.nextLine();
        int position = undoStack.search(searchAction);
        System.out.println("Search position for '" + searchAction + "': " + position);

        System.out.println("Is Stack empty: " + undoStack.empty());
        System.out.println("Final Stack: " + undoStack);
        System.out.println("Original Vector: " + actions);

        sc.close();
    }
}

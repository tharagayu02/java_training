import java.util.*;

public class MovieWatchList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<String> watchlist = new ArrayList<>();
        watchlist.add("Vikram");
        watchlist.add("Jailer");
        watchlist.add("Leo");
        watchlist.add("Master");
        System.out.println("Initial Watchlist: " + watchlist);
        try {
            System.out.print("\nEnter new movie name to add: ");
            String newMovie = sc.nextLine();
            System.out.print("Enter index position to insert (0 to " + watchlist.size() + "): ");
            int addIndex = sc.nextInt();
            sc.nextLine();
            watchlist.add(addIndex, newMovie);
            System.out.println("Updated Watchlist: " + watchlist);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Invalid index! Movie could not be added. Continuing...");
        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Index must be a number. Continuing...");
            sc.nextLine(); 
        }
        System.out.print("\nEnter movie name to remove: ");
        String removeMovie = sc.nextLine();
        if (watchlist.remove(removeMovie)) {
            System.out.println("'" + removeMovie + "' removed from watchlist.");
        } else {
            System.out.println("'" + removeMovie + "' was not found in the watchlist.");
        }
        System.out.print("\nEnter movie name to search: ");
        String searchMovie = sc.nextLine();
        if (watchlist.contains(searchMovie)) {
            System.out.println("Yes, '" + searchMovie + "' is in your watchlist.");
        } else {
            System.out.println("No, '" + searchMovie + "' is not in your watchlist.");
        }
        try {
            System.out.print("\nEnter index to view movie (0 to " + (watchlist.size() - 1) + "): ");
            int viewIndex = sc.nextInt();
            sc.nextLine();
            String movieAtIndex = watchlist.get(viewIndex);
            System.out.println("Movie at index " + viewIndex + ": " + movieAtIndex);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Invalid index! No movie exists at that position. Continuing...");
        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Index must be a number. Continuing...");
            sc.nextLine();
        }
        Collections.sort(watchlist);
        System.out.println("Movies: " + watchlist);
        System.out.println("Total number of movies: " + watchlist.size());
        sc.close();
    }
}

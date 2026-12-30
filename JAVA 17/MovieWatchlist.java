import java.util.*;

public class MovieWatchlist {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        List<String> movies = new ArrayList<>();

        movies.add("Vikram");
        movies.add("Jailer");
        movies.add("Leo");
        movies.add("Master");

        System.out.println("Initial Movies: " + movies);

        // Add movie at a position
        System.out.print("Enter position: ");
        int pos = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter movie name: ");
        String movie = sc.nextLine();

        if (pos >= 0 && pos <= movies.size()) {
            movies.add(pos, movie);
        } else {
            System.out.println("Invalid position!");
        }

        // Remove movie
        System.out.print("Enter movie to remove: ");
        String remove = sc.nextLine();
        movies.remove(remove);

        // Search movie
        System.out.print("Enter movie to search: ");
        String search = sc.nextLine();

        System.out.println("Movie present: "
                + movies.contains(search));

        // Display movie at index
        System.out.print("Enter index: ");
        int index = sc.nextInt();

        if (index >= 0 && index < movies.size()) {
            System.out.println("Movie: " + movies.get(index));
        } else {
            System.out.println("Invalid index!");
        }

        // Sort movies
        Collections.sort(movies);

        System.out.println("Final Watchlist: " + movies);
        System.out.println("Total Movies: " + movies.size());

        sc.close();
    }
}

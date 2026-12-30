import java.util.*;
public class linked_hash {
    public static void main(String[] args){
        LinkedHashSet<String> movie = new LinkedHashSet<>();
        movie.add("Leo");
        movie.add("One Piece");
        movie.add("Leo");
        movie.add("Doomsday");
        movie.add("Zero");

        System.out.println(movie.contains("Bleach"));
        movie.remove("Doomsday");
        System.out.println("Updated movie : " + movie);
        System.out.println("Total no.of movies : " + movie.size());
    }    
}

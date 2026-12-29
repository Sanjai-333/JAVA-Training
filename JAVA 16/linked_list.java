import java.util.*;
public class linked_list{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        LinkedList<String> movies = new LinkedList<>();
        for(int i = 0; i<5; i++){
            System.out.print("Enter a movie name : ");
            movies.add(sc.nextLine());
        }
        System.out.println("Movies : " + movies);
        movies.addFirst("Leo");
        System.out.println(movies);
        movies.addLast("Spider Man");
        System.out.println(movies);
        System.out.println("First movie : " + movies.peek());
        movies.poll();
        movies.remove("JJK");
        System.out.println(movies.contains("Leo"));
        System.out.println("Total movies : " + movies.size());
        System.out.println("Final Movies : " + movies);

        sc.close();
    }
}
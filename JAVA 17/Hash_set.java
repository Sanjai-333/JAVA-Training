import java.util.*;
public class Hash_set {
    public static void main(String[] args){
        HashSet<String> course = new HashSet<>();
        course.add("C");
        course.add("Python");
        course.add("C");
        course.add("Java");
        course.add("Python");
        course.add("C++");

        System.out.println(course.contains("C"));
        course.remove("Python");
        System.out.println("Updated course : " + course);
        System.out.println("Total no.of courses : " + course.size());

    }
}

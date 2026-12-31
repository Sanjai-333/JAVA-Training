import java.util.*;
public class lamda_03 {
    public static void main(String[] args){
        ArrayList<String> names = new ArrayList<>();
        names.add("Luffy");
        names.add("Zoro");
        names.add("Mikey");
        names.add("Asta");

        names.forEach(n -> System.out.println("Name : " + n));
    }   
}

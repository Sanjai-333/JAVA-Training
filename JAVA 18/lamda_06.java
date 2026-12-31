import java.util.*;
public class lamda_06 {
    public static void main(String[] args){
        ArrayList<String> students = new ArrayList<>();
        students.add("Luffy");
        students.add("Zoro");
        students.add("Mikey");
        students.add("Asta");

        students.forEach(i -> System.out.println("Name : " + i));
    
    }  
}

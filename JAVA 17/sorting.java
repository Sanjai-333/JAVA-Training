import java.util.*;
public class sorting {
    public static void main(String[] args){
        ArrayList<Integer> marks = new ArrayList<>();
        marks.add(80);
        marks.add(78);
        marks.add(100);
        marks.add(50);
        marks.add(10);

        Collections.sort(marks);
        System.out.println("Ascending order : ");
        System.out.println(marks);

        Collections.sort(marks,Collections.reverseOrder());
        System.out.println("Descending order : ");
        System.out.println(marks);
    }    
}

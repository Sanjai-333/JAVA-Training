import java.util.*;
public class iterator_01 {
    public static void main(String[] args){
        ArrayList<String> students = new ArrayList<>();
        students.add("Luffy");
        students.add("Zoro");
        students.add("Gojo");
        students.add("Mikey");

        Iterator<String> itr = students.iterator();
        while(itr.hasNext()){
            System.out.println(itr.next());
            String name = itr.next();
            if(name.equals("Zoro")){
                itr.remove();
            }
        }
        System.out.println("Updated students list : " + students); 
    }    
}

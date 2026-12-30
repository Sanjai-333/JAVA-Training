import java.util.*;
public class iterator_02 {
    public static void main(String[] args){
        ArrayList<String> sub = new ArrayList<>();
        sub.add("Java");
        sub.add("Python");
        sub.add("C");
        sub.add("C++");
        sub.add("R");

        ListIterator<String> itr = sub.listIterator();

        System.out.println("Forward : ");
        while(itr.hasNext()){
            String name = itr.next();
            System.out.println(name);
        }

        System.out.println();

        System.out.println("Backward : ");
        while(itr.hasPrevious()){
            String name = itr.previous();
            System.out.println(name);
        }
    }
    
}

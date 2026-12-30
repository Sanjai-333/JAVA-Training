import java.util.*;
public class tree_set {
    public static void main(String[] args){
        TreeSet<Double> price = new TreeSet<>();
        price.add(8977.0);
        price.add(3474.5);
        price.add(84356.35);
        price.add(498.9);
        price.add(84597.45);
        price.add(984.23);

        System.out.println("Ascending Order : " + price);
        System.out.println("Descending order : " + price.descendingSet());
        System.out.println("Smallest price : " + price.first());
        System.out.println("Largest price : " + price.last());
    }
}

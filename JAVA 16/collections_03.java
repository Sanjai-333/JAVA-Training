import java.util.*;
public class collections_03 {
    public static void main(String[] args){
        List<String> shopping = new ArrayList<>();

        shopping.add("Milk");
        shopping.add("Bread");
        shopping.add("watch");
        shopping.add("Mobile");
        shopping.add("Laptop");
        shopping.add("Milk");

        System.out.println("Shopping Items : " + shopping);

        shopping.set(1,"Cheese");
        System.out.println(shopping.contains("  Laptop"));

        shopping.remove(3);

        System.out.println("Final Shopping Items : " + shopping);
        
    }   
}

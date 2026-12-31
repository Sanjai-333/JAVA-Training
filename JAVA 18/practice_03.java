import java.util.*;
public class practice_03 {
    public static void main(String[] args) {

        TreeMap<Integer, String> map = new TreeMap<>();

        map.put(3, "Luffy");
        map.put(1, "Zoro");
        map.put(2, "Asta");

        System.out.println(map);

        System.out.println(map.get(2));

        map.remove(3);

        System.out.println(map);

        System.out.println(map.firstKey());

        System.out.println(map.lastKey());
    }
}
    


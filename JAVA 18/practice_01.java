import java.util.*;
public class practice_01 {
    public static void main(String[] args) {

        HashMap<Integer, String> map = new HashMap<>();

        map.put(1, "Luffy");
        map.put(2, "Zoro");
        map.put(3, "Asta");

        System.out.println(map);

        System.out.println(map.get(2));

        map.remove(3);

        System.out.println(map);

        System.out.println(map.containsKey(1));
    }
}


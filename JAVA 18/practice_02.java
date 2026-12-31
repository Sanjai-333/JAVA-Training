import java.util.*;

public class practice_02 {
    public static void main(String[] args) {

        LinkedHashMap<Integer, String> map = new LinkedHashMap<>();

        map.put(1, "Luffy");
        map.put(2, "Zoro");
        map.put(3, "Asta");

        System.out.println(map);

        System.out.println(map.get(1));

        map.put(2, "Zoro");

        System.out.println(map);

        map.remove(3);

        System.out.println(map);
    }
}





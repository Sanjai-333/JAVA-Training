import java.util.function.*;
public class lamda_07 {
    public static void main(String[] args){
        Function<Integer,Integer> cube = a -> {
            int cu = a * a * a;
            return cu;
        };
        int result = cube.apply(4);
        System.out.println("Cube : " + result);
    }
}

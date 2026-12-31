import java.util.function.*;
public class lamda_02 {
    public static void main(String[] args){
        Function<Integer,Integer> sq = num -> {
            int square = num * num;
            return square;
        };
        int result = sq.apply(5);
        System.out.println("Square : " + result);

    }
        
}

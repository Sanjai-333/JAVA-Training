import java.util.function.*;
public class lamda_04 {
    public static void main(String[] args){
        BiFunction<Integer,Integer,Integer> mult = (a,b) -> a * b;

        int result = mult.apply(2,8);
        System.out.println("Multiplication : " + result);
        
    }    
}
import java.util.function.*;
public class lamda_01 {
    public static void main(String[] args){
        BiFunction<Integer,Integer,Integer> add = (a,b) -> a + b;
        int result = add.apply(10,40);
        System.out.println("Sum : " + result);
    }  
}

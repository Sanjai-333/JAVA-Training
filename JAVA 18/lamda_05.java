import java.util.function.*;
public class lamda_05 {
    public static void main(String[] args){
        Function<Integer,String> num = a -> {
            if(a%2==0){
                return "Even";
            }else{
                return "Odd";
            }
        };
        String result = num.apply(8);
        System.out.println("The number is " + result);
    
    }
}

import java.util.function.*;
public class lamda {
    public static void main(String[] args){
        Consumer<String> display = name -> {
            System.out.println("Name : " + name);
        };
        display.accept("Luffy");

    }
    
}

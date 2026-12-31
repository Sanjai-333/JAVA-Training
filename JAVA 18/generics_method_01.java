public class generics_method_01 {
    public static <T> void display(T value){
        System.out.println("Value : " + value);
    }
    public static void main(String[] args){
        display(78);
        display(78.0);
        display("Luffy");
        display('A');
    }
    
}

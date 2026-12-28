public class exception_handling {
    public static void main(String[] args){
        try{
            int a = 30;
            int b = 0;
            int result = a/b;
            System.out.println(result);
        }
        catch(ArithmeticException e){
            System.out.println("Not divisible by 0");
        }
    }    
}

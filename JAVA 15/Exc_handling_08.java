import java.util.Scanner;
public class Exc_handling_08 {
    static void divide(int a, int b) throws ArithmeticException{
        if(b == 0){
            throw new ArithmeticException("The numbers can't be divisible by 0");
        }
        int c = a / b;
        System.out.println("Division : " + c);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 2 numbers");
        int a = sc.nextInt();
        int b = sc.nextInt();
        try{
            divide(a,b);
        }
        catch(ArithmeticException e){
            System.out.println(e.getMessage());
        }
        sc.close();
    }
    
}

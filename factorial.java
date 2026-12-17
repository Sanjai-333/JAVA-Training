import java.util.Scanner;
public class factorial {
    static int factorial_1(int n){
        if(n == 0 || n == 1){
            return 1;
        }
        return n * factorial_1(n-1);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");

        int num = sc.nextInt();
        int result = factorial_1(num);
        System.out.println("Factorial : " + result);
        sc.close();
    } 
}

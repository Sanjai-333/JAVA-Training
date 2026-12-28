import java.util.Scanner;
public class Exc_handling_06 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the product quantity : ");
        int quantity = sc.nextInt();
        if(quantity <= 0){
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }
        int total_price = quantity * 100;
        System.out.println("Total Price : " + total_price);
        sc.close();
    }   
}

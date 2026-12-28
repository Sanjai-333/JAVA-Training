import java.util.Scanner;
public class Exc_handling_04 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the balance amount : ");
        double balance = sc.nextDouble();
        System.out.print("Enter the withdrawal amount : ");
        double withdrawal = sc.nextDouble();
            if(withdrawal >= balance || withdrawal <= 0 ){
                throw new IllegalArgumentException("Insufficient bank balance..");
            }
            else{
                System.out.println("Cash Withdrawed successfully..");
                balance = balance - withdrawal;
                System.out.println("Remaining Balance : " + balance);
            }
        sc.close();
    }
}

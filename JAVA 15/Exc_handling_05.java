import java.util.Scanner;
public class Exc_handling_05 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a password : ");
        String password = sc.nextLine();
        if(password.length() < 8){
            throw new IllegalArgumentException("Password must contain atleast 8 characters..");
        }
        else{
            System.out.println("Password accepted..");
        }
        sc.close();
    }
}

import java.util.Scanner;
public class practice6 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age : ");
        int age=sc.nextInt();

        System.out.println("Enter your citizenship : ");
        String citizenship=sc.next();

        if (age>=18 && ("Indian".equals(citizenship))){
            System.out.println("You are eligible for voting..");
        }
        else{
            System.out.println("You are not eligible for voting..");
        }

        sc.close();

        
    }
    
}

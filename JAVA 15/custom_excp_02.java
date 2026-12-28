import java.util.Scanner;
class InSufficientException extends Exception{
    InSufficientException(String message){
        super(message);
    }
}
public class custom_excp_02 {
    static void bank(double withdrawal,double balance) throws InSufficientException{
        if(withdrawal > balance){
            throw new InSufficientException("Invalid bank balance..");
        }
        balance = balance - withdrawal;
        System.out.println("Cash withdrawal is successfull..");
        System.out.println("Remaining Balance : " + balance);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter balance : ");
        double balance = sc.nextDouble();
        System.out.print("Enter the withdrawal amount : ");
        double withdrawal = sc.nextDouble();
        try{
            bank(withdrawal, balance);
        }
        catch(InSufficientException e){
            System.out.println(e.getMessage());
        }
        sc.close();
    }   
}

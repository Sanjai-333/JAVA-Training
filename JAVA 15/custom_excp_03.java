import java.util.Scanner;
class InvalidMarksException extends Exception{
    InvalidMarksException(String message){
        super(message);
    }
}
public class custom_excp_03 {
    static void calculate(int mark) throws InvalidMarksException{
        if(mark < 0 || mark > 100){
            throw new InvalidMarksException("Mark should be entered from 0 to 100");
        }
        if(mark > 35){
        System.out.println("Pass");
        }else{
            System.out.println("Fail");
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your mark : ");
        int mark = sc.nextInt();
        try{
            calculate(mark);
        }
        catch(InvalidMarksException e){
            System.out.println(e.getMessage());
        }
        sc.close();
    } 
}

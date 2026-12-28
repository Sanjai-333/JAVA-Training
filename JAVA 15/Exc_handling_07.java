import java.util.Scanner;
public class Exc_handling_07 {
    static void checkage(int age) throws Exception{
        if(age < 18){
            throw new Exception("Not eligible");
        }
        System.out.println("Eligible for registration");
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();
        try{
            checkage(age);
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        sc.close();        
    }  
}

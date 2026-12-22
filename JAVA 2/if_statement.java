import java.util.Scanner;
public class if_statement {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter your mark : ");
        int mark=sc.nextInt();

        if(mark>=35){
            System.out.println("Pass");

            if(mark>=90){
                System.out.println("Distinction");
            }
        }
        else{
            System.out.println("Fail");
        }

        System.out.println("Code is completed...");
        
        
        sc.close();
    }
    
}




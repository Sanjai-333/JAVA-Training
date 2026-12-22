import java.util.Scanner;
public class practice5 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number 1 : ");
        int a = sc.nextInt();

        System.out.print("Enter a number 2 : ");
        int b = sc.nextInt();

        if(a>b){
            System.out.println("A is the largest number");
            }
        else if(a==b){
            System.out.println("Both numbers are equal");
        }
        else{
            System.out.println("B is the largest number");
        }

        sc.close();
        


    }
    
}

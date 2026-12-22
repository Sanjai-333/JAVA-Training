import java.util.Scanner;
public class practice7 {
    public static void main(String[] args){
        
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter a number :  ");
        int num1 = sc.nextInt();

        System.out.print("Enter a number 2 : ");
        int num2 = sc.nextInt();

        System.out.print("Enter a number 3 : ");
        int num3 = sc.nextInt();

        if(num1 > num2){
            if(num1 > num3){
                System.out.println(num1 + " is the largest number");
            }
        }
        else if(num1 < num2){
            if(num2 > num3){
                System.out.println(num2 + " is the largest number");
            }
        }
        else{
            System.out.println(num3 + " is the largest number");
        }

        sc.close();


    }
    
}

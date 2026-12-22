import java.util.Scanner;
public class armstrong {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = sc.nextInt();
        int original = n;
        int temp = n;
        int count = 0;
        int sum = 0;
        
        while(temp!=0){
            temp=temp/10;
            count++;
        }
        while(original != 0){
            int digit = original % 10;
            sum = sum + (int) Math.pow(digit,count);
            original = original / 10;
        }
        if(sum==n){
            System.out.println(n + " is a Armstrong number");
        }
        else{
            System.out.println(n + " is a not a armstrong number");
        }

        sc.close();

    }
}
    

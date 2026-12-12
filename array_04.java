import java.util.Scanner;
public class array_04 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your array size : ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i<n ;i++){
            System.out.println("Enter your number : ");
            arr[i] = sc.nextInt();
        }
        for(int i = 0; i<n ;i++){
            System.out.println(arr[i]);
        }
        sc.close();
    }
        
}

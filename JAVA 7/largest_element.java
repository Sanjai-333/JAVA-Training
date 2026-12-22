import java.util.Scanner;
public class largest_element{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no.of rows : ");
        int rows = sc.nextInt();
        System.out.print("Enter the no.of columns : ");
        int cols = sc.nextInt();
        System.out.println("Enter the matrix elements : ");
        int[][] arr = new int[rows][cols];

        for(int i = 0; i<rows; i++){
            for(int j = 0; j<cols; j++){
                arr[i][j] = sc.nextInt();
            }
        }
        int max = arr[0][0];
        
        for(int i = 0; i<rows; i++){
            for(int j = 0; j<cols; j++){
                if(arr[i][j] > max){
                    max = arr[i][j];
                }
            }
        }
        System.out.println("Largest element : " + max);
        sc.close();


    }
}
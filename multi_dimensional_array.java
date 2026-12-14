import java.util.Scanner;
public class multi_dimensional_array{
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter sections : ");
        int sections = sc.nextInt();
        System.out.print("Enter rows : ");
        int rows = sc.nextInt();
        System.out.print("Enter columns : ");
        int columns = sc.nextInt();

        System.out.println("Enter array elements : ");
        int[][][] arr = new int[sections][rows][columns];

        for(int i = 0; i<sections;i++){
            for(int j = 0 ; j<rows ; j++){
                for(int k = 0; k<columns ;k++){
                    arr[i][j][k] = sc.nextInt();
                }
            }
        }

        System.out.println("Multi-Dimensional Arrays : ");
        
        for(int i = 0; i<sections;i++){
            for(int j = 0 ; j<rows ; j++){
                for(int k = 0; k<columns ;k++){
                    System.out.print(arr[i][j][k] + " ");
                }
                System.out.println();
            }
            System.out.println();
        }
        sc.close();
    }
}

import java.util.Scanner;
public class matrix_addition {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the rows : ");
        int rows = sc.nextInt();
        System.out.print("Enter the columns : ");
        int columns = sc.nextInt();

        int[][] arr1 = new int[rows][columns];
        int[][] arr2 = new int[rows][columns];
        int[][] arr3 = new int[rows][columns];

        System.out.println("Enter the first matrix : ");
        for(int i = 0; i<rows; i++){
            for(int j = 0; j<columns; j++){
                arr1[i][j] = sc.nextInt();    
            }
        }
        System.out.println("Enter the second matrix : ");
        for(int i = 0; i<rows; i++){
            for(int j = 0;j<columns;j++){
                arr2[i][j] = sc.nextInt();
            }
        }
        for(int i = 0; i<rows; i++){
            for(int j = 0; j<columns; j++){
                arr3[i][j] = arr1[i][j] + arr2[i][j];
            }
        }
        System.out.println("Matrix Addition : ");
        for(int i = 0; i<rows ;i++){
            for(int j = 0; j<columns; j++){
                System.out.print(arr3[i][j] + " ");

            }
            System.out.println();
        }
        sc.close();

    }
    
}

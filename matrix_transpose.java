import java.util.Scanner;
public class matrix_transpose {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the rows : ");
        int rows = sc.nextInt();
        System.out.print("Enter the columns : ");
        int columns = sc.nextInt();
        int[][] A = new int[rows][columns];
        int[][] transpose = new int[columns][rows];
        
        System.out.println("Enter the array elements : ");
        for(int i = 0; i<rows ;i++){
            for(int j = 0; j<columns ;j++){
                A[i][j] = sc.nextInt();
            }
        }
        for(int i = 0; i<rows ;i++){
            for(int j =0;j<columns ; j++){
                transpose[j][i] = A[i][j];
            }
        }
        for(int i = 0; i<columns ; i++){
            for(int j = 0; j<rows ; j++){
                System.out.print(transpose[i][j] + " ");
            }
            System.out.println();
        }
        sc.close();
    }   
}
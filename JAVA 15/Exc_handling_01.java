public class Exc_handling_01 { 
    public static void main(String[] args){
        int[] arr = {1,2,3,4};
        try{
            int result = 10/0;
            System.out.println(result);
        }
        catch(ArithmeticException e){
            System.out.println("Cannot of divisible by 0..");
        }
        try{
            System.out.println(arr[4]);
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Invalid array index..");
        }
    }
}

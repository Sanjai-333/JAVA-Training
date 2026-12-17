public class practice_03 {
    static int add(int a, int b){
        int sum = a + b;
        return sum;
    }
    static int subtraction(int a, int b){
        int sub = a - b;
        return sub;
    }
    static float division(int a, int b){
        float div = a/b;
        return div;
    }
    static int multiply(int a, int b){
        int mul = a * b;
        return mul;
    }
    public static void main(String[] args){
        System.out.println("Add : " + add(4,7));
        System.out.println("Subtraction : " + subtraction(6,7));
        System.out.println("Division : " + division(8,2));
        System.out.println("Multiplication : " + multiply(6,9));
    }    
}

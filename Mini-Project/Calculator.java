public class Calculator{
    static int add(int a, int b){
        int sum = a + b;
        return sum;
    }
    static int sub(int a, int b){
        int sub = a - b;
        return sub;
    }
    static int multiply(int a, int b){
        int mul = a * b;
        return mul;
    }
    static float div(float a, float b){
        float div = a / b;
        return div;
    }
    public static void main(String[] args){
        System.out.println("Add : " + add(5,6));
        System.out.println("Sub : " + sub(7,3));
        System.out.println("Multiplication : " + multiply(5,6));
        System.out.println("Division : " + div(22,123));

        
    }   
}
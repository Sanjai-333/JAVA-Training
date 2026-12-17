public class methods_01 {
    static void display(){
        System.out.println("Hello");
    }
    static int add(int a, int b){
        int sum = a + b;
        return sum;
    }
    public static void main(String[] args){
        display();
        int result = add(5,6);
        System.out.println("Add : " + result);
    }
    
}

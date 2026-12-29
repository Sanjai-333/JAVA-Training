import java.util.*;
public class stack {
    public static void main(String[] args){
        Stack<Integer> num = new Stack<>();
        Scanner sc = new Scanner(System.in);
        for(int i = 0; i<5 ; i++){
            System.out.print("Enter a number : ");
            num.push(sc.nextInt());
        }
        System.out.println(num.search(2));
        System.out.println("Removed element : " + num.pop());
        System.out.println("Top element : " + num.peek());
        sc.close();
    }    
}

import java.util.Scanner;
public class String_01 {
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter a String : ");
        String s = sc.nextLine();
        StringBuilder sb = new StringBuilder(s);

        for(int i = 0; i<sb.length(); i++){
            if(sb.charAt(i) == sb.charAt(i+1)){
                sb.deleteCharAt(i);
                sb.deleteCharAt(i+i);
            }
        }
        System.out.println(sb);
        sc.close();
        
    }
}

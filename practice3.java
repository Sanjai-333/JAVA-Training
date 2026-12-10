import java.util.Scanner;
public class practice3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your favourite anime : ");
        String name = sc.nextLine();

        System.out.print("Enter your favourite character : ");
        String character = sc.nextLine();

        System.out.print("Enter the total episodes : ");
        int episodes = sc.nextInt();

        System.out.print("Is this anime is relased in Japan? : ");
        boolean answer = sc.nextBoolean();

        System.out.println("Anime : " + name);
        System.out.println("Character : " + character);
        System.out.println("Episodes : " + episodes);
        System.out.println("Is this anime is released in japan : " + answer);

        sc.close();

    }
}

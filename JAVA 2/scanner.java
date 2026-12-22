import java.util.Scanner;
public class scanner {
    public static void main(String[] args){;
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter your name:");
    String name=sc.nextLine();

    System.out.println("Enter your age:");
    int age=sc.nextInt();

    System.out.println("Enter your mark:");
    int mark=sc.nextInt();

    System.out.println("Name: " + name);
    System.out.println("Age: " + age);
    System.out.println("Marks: " + mark);

    sc.close();

    }

    
}

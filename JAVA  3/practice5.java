import java.util.Scanner;
public class practice5 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int choice;
        do{
            System.out.println("--Menu--");
            System.out.println("1.Home");
            System.out.println("2.Profile");
            System.out.println("3.Settings");
            System.out.println("4.Exit");

            choice = sc.nextInt();
            switch(choice){
                case 1:
                    System.out.println("Home page is opening..");
                    break;
                case 2:
                    System.out.println("Profile page is opening..");
                    break;
                case 3:
                    System.out.println("Settings page is opening..");
                    break;
                case 4:
                    System.out.println("Exited..");
                    break;
                default:
                    System.out.println("Exiting from the menu..");

            }

        }while(choice != 0);

        sc.close();

    }
    
}

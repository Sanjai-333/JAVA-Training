import java.util.Scanner;
import java.util.Random;
public class game {
    static int  getcomputer(){
        Random random=new Random();
        int computer=random.nextInt(3);
        System.out.println("Computer choice is "+computer);
        return computer + 1;
    }
    void displaychoice(){
        System.out.println("Your Choices are..");
        System.out.println("1 ==> Scissor");
        System.out.println("2 ==> Rock");
        System.out.println("3 ==> Paper");
    }
    void checkwinner(int u,int c){
        if(u==1 && c==3){
            System.out.println("User Win the game");

        }else if(u==2 && c==1){
            System.out.println("User Win the game");
        }else if(u==3 && c==2){
            System.out.println("User Win the game");
        }else if(c==1 && u==3){
            System.out.println("Computer Win the game");
        }else if(c==2 && u==1){
            System.out.println("Computer Win the game");
        }else if(c==3 && u==2){
            System.out.println("Computer Win the game");
        }else if(c==1 && u==1){
            System.out.println("Game Draw");
        }else if(c==2 && u==2){
            System.out.println("Game Draw");
        }else if(c==3 && u==3){
            System.out.println("Game Draw");
        }else{
            System.out.println("Invalid Choice!..Enter the number from user 1-3");
        }

    }

     public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        game user=new game();
        user.displaychoice();

        System.out.print("Enter your choice by number : ");
        int user_choice= sc.nextInt();
        int comp_choice = getcomputer();
        user.checkwinner(user_choice,comp_choice);

       sc.close();
     }
    
}

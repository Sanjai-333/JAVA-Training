import java.util.Scanner;
public class practice9 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the purchase amount : ");
        int pa = sc.nextInt();

        System.out.print("Enter the membership type (Premium/Regular) :");
        String mt = sc.next();

        if(pa >= 5000){
            if(mt.equals("Premium")){
                double disc = pa*0.2;
                double ad = pa - disc;
                System.out.println("You get a discount of 20% for your purchase..");
                System.out.println("Your purchase amount is : " + ad);
            }
            else if(mt.equals("Regular")){
                double disc = pa*0.1;
                double as = pa - disc;                
                System.out.println("You get a discount of 10% for your purchase..");
                System.out.println("Your purchase amount is : " + as);
            }
        }

        else if(pa >= 2000){
                double disc = pa*0.05;
                double fd = pa - disc;
                System.out.println("You get a discount of 5% for your purchase..");
                System.out.println("Your purchase amount is : " + fd);
        }
        else{
            System.out.println("Your purchase amount is : " + pa);
        }

        sc.close();
        }

    }
    


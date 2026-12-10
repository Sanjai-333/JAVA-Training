import java.util.Scanner;
public class electricity_bill {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Units : ");
        int unit = sc.nextInt();
        double bill;

        if(unit<0){
            System.out.println("Invali unit..");
        }
        else if(unit <= 100){
            bill = unit * 1.5;
            System.out.println("Bill : " + bill);
        }
        else if (unit <= 200){
            bill = unit * 2.5;
            System.out.println("Bill : " + bill);
        }
        else if(unit <= 300){
            bill = unit * 4;
            System.out.println("Bill : " + bill);
        }
        else{
            bill = unit * 5;
            System.out.println("Bill : " + bill);
        }

        sc.close();
    }    
}

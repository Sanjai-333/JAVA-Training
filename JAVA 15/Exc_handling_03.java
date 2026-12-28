import java.util.Scanner;
public class Exc_handling_03 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        try{
            System.out.println("Program started..");
            double basic_salary;
            double bonus;
            double final_salary;
            try {
                System.out.print("Enter the basic salary : ");
                basic_salary = sc.nextDouble();
                System.out.print("Enter the bonus amount : ");
                bonus = sc.nextDouble();
                final_salary = (basic_salary + bonus);
                System.out.println("Final Salary : " + final_salary);
            }
            catch(Exception e){
                System.out.println("Invalid input..");
            }           
        }catch(Exception e){
            System.out.println("The final salary can't be calculated..");
        }
        System.out.println("Program Completed..");
        sc.close();
    }  
}

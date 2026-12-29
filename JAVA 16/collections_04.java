import java.util.*;
public class collections_04 {

    public static void main(String[] args){
        ArrayList<Double> salary = new ArrayList<>();

        Scanner sc = new Scanner(System.in);

        for(int i = 0; i<5; i++){
            System.out.print("Enter your salary : ");
            double n = sc.nextDouble();
            salary.add(n);
        }
        
        System.out.println("Salaries : " + salary);
        System.out.println("Number of salaries : " + salary.size());

        System.out.println(salary.contains(25000.0));

        salary.set(2,10000.00);

        System.out.println("Final Salary List : " + salary);

        sc.close();
    }    
}

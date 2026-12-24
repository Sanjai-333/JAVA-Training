import java.util.Scanner;
class Emp_01{
    protected String name;
    protected double baseSalary;

    Emp_01(String name,double baseSalary){
        this.name = name;
        this.baseSalary = baseSalary;
    }
    double calculateSalary(){
        double salary = baseSalary;
        return salary;
    }
}
class Manager_01 extends Emp_01{

    Manager_01(String name,double baseSalary){
        super(name,baseSalary);
    }

    @Override
    double calculateSalary(){
        double salary = baseSalary + (baseSalary * 1.20);
        return salary;
    }
}
class Intern_01 extends Emp_01{

    Intern_01(String name,double baseSalary){
        super(name,baseSalary);
    }

    @Override
    double calculateSalary(){
        double salary = (baseSalary * 0.50);
        return salary;
    }
}
public class practice_04{
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of staffs : ");
        int n = sc.nextInt();
        String[] arr = new String[n];
        System.out.print("Enter the base Salary : ");
        double baseSalary = sc.nextDouble();

        for(int i = 0; i<n; i++ ){
            System.out.print("Enter your position : ");
            String position = sc.next();
            System.out.print("Enter your name : ");
            String name = sc.next();
            if(position.equals("E")){
                Emp_01 s = new Emp_01(name,baseSalary);
                arr[i] = String.format("E %s %.2f", name ,s.calculateSalary());
            }
            else if(position.equals("M")){
                Manager_01 s1 = new Manager_01(name,baseSalary);
                arr[i] = String.format("M %s %.2f" ,name,s1.calculateSalary());
            }
            else if(position.equals("I")){
                Intern_01 s2 = new Intern_01(name,baseSalary);
                arr[i] = String.format("I %s %.2f",name,s2.calculateSalary());
            }
        }
        for(int i = 0; i<n; i++ ){
            System.out.printf(arr[i]);
            System.out.println();
        }
        sc.close();
    }
    
}
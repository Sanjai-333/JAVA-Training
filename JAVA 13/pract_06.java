class Employee{
    void calculateBonus(double salary){
        System.out.println("Salary : " + salary);
    }
}
class Manager extends Employee{
    @Override
    void calculateBonus(double salary){
        double bonus;
        bonus = salary * 0.15;
        super.calculateBonus(salary);
        System.out.println("Bonus : " + bonus);
        System.out.println("Total Salary : " + (salary + bonus));
    }
}

public class pract_06 {
    public static void main(String[] args){
        Employee s1 = new Manager();
        s1.calculateBonus(1000);
    }
}



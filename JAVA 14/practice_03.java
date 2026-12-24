class Employee {
    String employeeName;

    Employee(String employeeName) {
        this.employeeName = employeeName;
    }

    void calculateSalary() {
        System.out.println("Salary");
    }
}

class FullTimeEmployee extends Employee {
    double basicSalary, bonus;

    FullTimeEmployee(String name, double basicSalary, double bonus) {
        super(name);
        this.basicSalary = basicSalary;
        this.bonus = bonus;
    }

    @Override
    void calculateSalary() {
        double salary = basicSalary + bonus;

        System.out.println("Employee Name: " + employeeName);
        System.out.println("Employee Type: Full Time");
        System.out.println("Total Salary: " + salary);
    }
}

class PartTimeEmployee extends Employee {
    double hoursWorked, hourlyRate;

    PartTimeEmployee(String name, double hoursWorked, double hourlyRate) {
        super(name);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    void calculateSalary() {
        double salary = hoursWorked * hourlyRate;

        System.out.println("Employee Name: " + employeeName);
        System.out.println("Employee Type: Part Time");
        System.out.println("Total Salary: " + salary);
    }
}

public class practice_03 {
    public static void main(String[] args) {

        Employee e;

        e = new FullTimeEmployee("Luffy", 30000, 5000);
        e.calculateSalary();

        System.out.println();

        e = new PartTimeEmployee("Zoro", 80, 200);
        e.calculateSalary();
    }
}
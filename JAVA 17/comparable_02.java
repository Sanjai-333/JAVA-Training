import java.util.*;
class Employee implements Comparable<Employee>{
    int id;
    String name;
    int salary;
    Employee(int id,String name, int salary){
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    public int compareTo(Employee s){
        return this.salary - s.salary;
    }
}

public class comparable_02 {
    public static void main(String[] args){
        ArrayList<Employee> employees = new ArrayList<>();
        employees.add(new Employee(101, "Luffy",10000));
        employees.add(new Employee(102, "Zoro", 20000));
        employees.add(new Employee(103, "Mikey", 15000));
        employees.add(new Employee(104, "Asta", 50000));

        Collections.sort(employees,Collections.reverseOrder());

        System.out.println("Employees sorted by Salary");

        for(Employee s : employees){
            System.out.println(s.id + " " + s.name + " " + s.salary);
        }

    }
    
}

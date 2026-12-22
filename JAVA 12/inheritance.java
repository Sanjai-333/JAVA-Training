class Employee{
    int emp_id ;
    String Name ;
    double salary;

    void display(int emp_id,String Name,double salary){
        this.emp_id = emp_id;
        this.Name = Name;
        this.salary = salary;

        System.out.println("Emp_id : " + emp_id);
        System.out.println("Name : " + Name);
        System.out.println("Salary : " + salary);
    }
}
class developer extends Employee{

}

class manager extends Employee{

}
public class inheritance{
    public static void main(String[] args){
        Employee s1 = new Employee();

        System.out.println("---Employee---");

        s1.display(10,"Luffy",100000);

        System.out.println();
        System.out.println("---Developer---");

        developer s2 = new developer();
        s2.display(20,"Zoro",20000);

        System.out.println();
        System.out.println("---Manager---");

        manager s3 = new manager();
        s3.display(30,"Asta",10000);
    }
}

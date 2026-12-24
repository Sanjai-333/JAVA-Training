abstract class Employee{
    String Name;
    int id;
    void work(){
        System.out.println("Work is started..");
    }
    abstract void experience();
}
class Manager extends Employee{
    void experience(){
        System.out.println("Experience : 10 years");
    }
}
class HR extends Employee{
    void experience(){
        System.out.println("Expericence : 12 years");
    }
}
public class abstraction_emp {
    public static void main(String[] args){
        Manager s1 = new Manager();
        s1.work();
        s1.experience();
        System.out.println();
        HR s2 = new HR();
        s2.work();
        s2.experience();
    }    
}

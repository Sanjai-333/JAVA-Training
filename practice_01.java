public class practice_01 {
    String emp_name;
    int age;
    double salary;
    practice_01(String emp_name,int age,double salary){
        this.emp_name = emp_name;
        this.age = age;
        this.salary = salary;    
    }
    void display(){
        System.out.println("Name : " + emp_name);
        System.out.println("Age : " + age);
        System.out.println("Salary : " + salary);
    }
    public static void main(String[] args){
        practice_01 s1 = new practice_01("Luffy",10,10000); 
        s1.display();
    }
}

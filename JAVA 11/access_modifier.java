public class access_modifier {
    private int salary = 10000;
    int age = 20;
    protected String dept = "CSE";
    public String name = "ABC";

    void display(){
        System.out.println(salary);
        System.out.println(age);
        System.out.println(dept);
        System.out.println(name);
    }
}
class Main{
    public static void main(String[] args){
        access_modifier s1 = new access_modifier();

        s1.display();

        System.out.println(s1.age);
        System.out.println(s1.dept);
        System.out.println(s1.name);
    }
}

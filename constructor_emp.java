public class constructor_emp {
    String name;
    int age;

    constructor_emp(String n, int a){
        name = n;
        age = a;
    }

    void display(){
        System.out.println("Employee Name : " + name);
        System.out.println("Employee Age : " + age);
    }
    public static void main(String[] args){
        constructor_emp s1 = new constructor_emp("Luffy",21);
        constructor_emp s2 = new constructor_emp("Zoro",23);

        s1.display();
        s2.display();
    }    
}

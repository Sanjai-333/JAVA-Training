public class constructor_this{
    String name;
    int age;
    String dept;

    constructor_this(){  // C-1 No parameter
        name = "ABC";
        age = 20;
        dept = "MECH";
    }
    constructor_this(String name){  // C-2 One parameter
        this.name = name;
        age = 20;
        dept = "MECH"; 
    }
    constructor_this(String name,int age){  // C-3 Two parameter
        this.name = name;
        this.age = age;
        dept = "MECH";
    }
    constructor_this(String name,int age,String dept){     // C-4 Three parameter
        this.name = name;
        this.age = age;
        this.dept = dept;
    }
    void display(){
        System.out.println("Name : " + name);
        System.out.println("Age : " + age);
        System.out.println("Department : " + dept);
    }
    public static void main(String[] args){
        constructor_this s1 = new constructor_this();
        constructor_this s2 = new constructor_this("QWE");
        constructor_this s3 = new constructor_this("DEF",20);
        constructor_this s4 = new constructor_this("AHK",20,"MECH");

        s1.display();
        s2.display();
        s3.display();
        s4.display();
    }
}
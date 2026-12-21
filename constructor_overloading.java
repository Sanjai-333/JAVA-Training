public class constructor_overloading{
    String name;
    int age;
    String dept;

    constructor_overloading(){  //C-1 No parameter
        name = "ABC";
        age = 20;
        dept = "MECH";
    }
    constructor_overloading(String n){  //C-2 One parameter
        name = n;
        age = 20;
        dept = "MECH"; 
    }
    constructor_overloading(String n,int a){  //C-3 Two parameter
        name = n;
        age = a;
        dept = "MECH";
    }
    constructor_overloading(String n,int a,String d){     //C-4 Three parameter
        name = n;
        age = a;
        dept = d;
    }
    void display(){
        System.out.println("Name : " + name);
        System.out.println("Age : " + age);
        System.out.println("Department : " + dept);
    }
    public static void main(String[] args){
        constructor_overloading s1 = new constructor_overloading();
        constructor_overloading s2 = new constructor_overloading("QWE");
        constructor_overloading s3 = new constructor_overloading("DEF",20);
        constructor_overloading s4 = new constructor_overloading("AHK",20,"MECH");

        s1.display();
        s2.display();
        s3.display();
        s4.display();
    }
}
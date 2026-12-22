public class parameterized_constructor {
    String name;
    int age;

    parameterized_constructor(String n, int a){
        name = n;
        age = a;
    }
    void display(){
        System.out.println("Student name : " + name);
        System.out.println("student Age : " + age);
    }
    public static void main(String[] args){
        parameterized_constructor s1 = new parameterized_constructor("Luffy",21);
        parameterized_constructor s2 = new parameterized_constructor("Zoro",13);

        s1.display();
        s2.display();
    }    
}





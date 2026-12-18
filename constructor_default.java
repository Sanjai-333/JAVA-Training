public class constructor_default {
    String name;
    int age;

    void display(){
        System.out.println("Student Name : " + name);
        System.out.println("Student Age : " + age);
    }
    public static void main(String[] args){
        constructor_default s1 = new constructor_default();
        s1.display();
    }    
}

class Parent{
    void display(){
        System.out.println("Parent class method");
    }
}
class child extends Parent{
    void display(){
        System.out.println("Child class method");
    }

    void show(){
        display();
        super.display();
    }
}
public class super_method{
    public static void main(String[] args){
        child s1 = new child();
        s1.show();
    }
}


class Animal {
    void eat(){
        System.out.println("Animal is eating..");
    }
}
class Dog extends Animal{
    void bark(){
        System.out.println("Dog is barking..");
    }
}
public class inheritance_02{
    public static void main(String[] args){
        Dog s1 = new Dog();
        s1.eat();
        s1.bark();
    }
}

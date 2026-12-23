class Animal{
    void sound(){
        System.out.println("Animal makes a sound");
    }
}
class Dog extends Animal{
    @Override
    void sound(){
        System.out.println("Dog Barks");
    }
}
class Cat extends Animal{
    @Override
    void sound(){
        System.out.println("Cat Meows");
    }
}
public class overriding {
    public static void main(String[] args){
        Dog s1 = new Dog();
        s1.sound();
        Cat s2 = new Cat();
        s2.sound();
    }  
}
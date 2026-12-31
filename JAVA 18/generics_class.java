class Box <T> {
    T value;
    Box(T value){
        this.value = value;
    }
    void display(){
        System.out.println("Value : " + value);
    }
}
public class generics_class{
    public static void main(String[] args){
        Box<Integer> obj1 = new Box<>(78);
        Box<Double> obj2 = new Box<>(78.0);
        Box<String> obj3 = new Box<>("Luffy");

        obj1.display();
        obj2.display();
        obj3.display();
    }
}
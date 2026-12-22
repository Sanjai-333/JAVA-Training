class fruit{
    String name = "Mango";
}
class juice extends fruit{
    String name = "Apple juice";
    void display(){
        System.out.println(name);
        System.out.println(super.name + " juice");
    }
}
public class super_variable{
    public static void main(String[] args){
        juice s1 = new juice();
        s1.display();
    }
}

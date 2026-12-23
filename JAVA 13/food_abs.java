abstract class Food{
    //Instance Variable
    String FoodName;
    //Constructor
    Food(String FoodName){
        this.FoodName = FoodName;
    }
    abstract void preparefood();
}
class Pizza extends Food{
    //Constructor
    Pizza(){
        super("Pizza");
    }

    @Override
    void preparefood(){
        System.out.println("Preparing : " + FoodName);
        System.out.println("Adding Cheese");
        System.out.println(FoodName + " is ready!!");
    }
}
class Burger extends Food{
    Burger(){
        super("Burger");
    }
    @Override
    void preparefood(){
        System.out.println("Preparing : " + FoodName);
        System.out.println("Adding Veggies");
        System.out.println(FoodName + " is ready!!");
    }
}

public class food_abs {
    public static void main(String[] args){
        Pizza s1 = new Pizza();
        s1.preparefood();
        System.out.println();
        Burger s2 = new Burger();
        s2.preparefood();
    }    
}

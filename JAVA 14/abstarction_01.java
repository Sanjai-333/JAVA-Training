abstract class Vehicle{
    String brand;
    void start(){
        System.out.println("Vehicle Started");
    }
    abstract void fuelType();
}
class Car extends Vehicle{
    void fuelType(){
        System.out.println("Petrol");
    }
}
public class abstarction_01 {
    public static void main(String[] args){
        Car s1 = new Car();
        s1.start();
        s1.fuelType();
    }   
}

class Vehicle{
    void start(){
        System.out.println("Vehicle is starting..");
    }
}
class Bus extends Vehicle{
    @Override 
    void start(){
        super.start();
        System.out.println("Bus is starting..");
    } 
}
class Car extends Vehicle{
    @Override
    void start(){
        System.out.println("Car is starting..");
    }
}
class Bike extends Vehicle{
    @Override
    void start(){
        System.out.println("Bike is starting..");
    }
}
public class pract_05 {
    public static void main(String[] args){
        Vehicle s1 = new Bus();
        s1.start();
        Vehicle s2 = new Car();
        s2.start();
        Vehicle s3 = new Bike();
        s3.start();
    }
}
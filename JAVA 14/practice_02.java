abstract class Shape {
    double Area() {
        System.out.println("Area of the Shape..");
        return 0;
    }
    abstract double calculateArea();
}

class Circle extends Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double calculateArea() {
        double area = 3.14 * radius * radius;
        return area;
    }
}

class Rectangle extends Shape {
    double length, breadth;

    Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    @Override
    double calculateArea() {
        double area = length * breadth;
        return area;
    }
}

class Triangle extends Shape {
    double base, height;

    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    double calculateArea() {
        double area = 0.5 * base * height;
        return area;
    }
}

public class practice_02{
    public static void main(String[] args) {

        Shape s1 = new Circle(2);
        System.out.println("Circle Area : " + s1.calculateArea());

        Shape s2 = new Rectangle(1, 5);
        System.out.println("Rectangle Area : " + s2.calculateArea());

        Shape s3 = new Triangle(40, 90);
        System.out.println("Triangle Area : " + s3.calculateArea());

        System.out.println();

        if((s1.calculateArea() > s2.calculateArea()) &&
            (s1.calculateArea() > s3.calculateArea())){
            System.out.println("Circle has the highest area..");
        }
        else if((s2.calculateArea() > s1.calculateArea()) &&
            (s2.calculateArea() > s3.calculateArea())){
                System.out.println("Rectangle has the highest area..");
        }
        else{
            System.out.println("Triangle has the highest area..");
        } 
    }
}

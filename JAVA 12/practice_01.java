class Student {
    private int rollNo;
    private String name;
    private int marks;

    // Constructor
    Student(int rollNo, String name, int marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    // Getters
    public int getRollNo() {
        return rollNo;
    }

    public String getName() {
        return name;
    }

    public int getMarks() {
        return marks;
    }

    // Method to display student details
    public void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
    }
}

public class practice_01 {
    public static void main(String[] args) {
        
        Student s1 = new Student(1, "Arun", 85);
        Student s2 = new Student(2, "Bala", 95);
        Student s3 = new Student(3, "Kumar", 90);

        // Finding topper
        Student topper = s1;

        if (s2.getMarks() > topper.getMarks()) {
            topper = s2;
        }

        if (s3.getMarks() > topper.getMarks()) {
            topper = s3;
        }

        System.out.println("Class Topper Details:");
        topper.display();
    }
}
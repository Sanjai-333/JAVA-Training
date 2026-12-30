import java.util.*;
class Student implements Comparable<Student>{
    int id;
    String name;
    int marks;
    Student(int id,String name, int marks){
        this.id = id;
        this.name = name;
        this.marks = marks;
    }
    public int compareTo(Student s){
        return this.marks - s.marks;
    }
}

public class comparable_01 {
    public static void main(String[] args){
        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student(101, "Luffy", 100));
        students.add(new Student(102, "Zoro", 90));
        students.add(new Student(103, "Mikey", 97));
        students.add(new Student(104, "Asta", 86));

        Collections.sort(students,Collections.reverseOrder());

        System.out.println("Students sorted by marks");

        for(Student s : students){
            System.out.println(s.id + " " + s.name + " " + s.marks);
        }

    }
}

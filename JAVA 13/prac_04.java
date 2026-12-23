class Student{
    void total(int a,int b,int c,int d){
        int total = a + b + c + d;
        double avg = total / 4;
        System.out.println("Total marks : " + total);
        System.out.println("Average : " + avg);
    }
    void total(int a,int b){
        int total = a + b;
        double avg = total / 2;
        System.out.println("Total marks : " + total);
        System.out.println("Average : " + avg);
    }
    void total(int a, int b, int c){
        int total = a + b + c;
        double avg = total/3;
        System.out.println("Total marks : " + total);
        System.out.println("Average : " + avg);
    }
}
public class prac_04{
    public static void main(String[] args){
        Student s1 = new Student();
        s1.total(34,23,54,53);
        s1.total(34,32);
        s1.total(100,96,98);
    }
}

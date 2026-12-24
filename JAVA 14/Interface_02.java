interface Student{
    void Study();
}
interface Employee_01{
    void Work();
}
class Person implements Student,Employee_01{
    public void Study(){
        System.out.println("Luffy is studying..");
    }
    public void Work(){
        System.out.println("Zoro is working..");
    }
}
public class Interface_02{
    public static void main(String[] args){
        Person s1 = new Person();
        s1.Study();
        System.out.println();
        s1.Work();
    }
}

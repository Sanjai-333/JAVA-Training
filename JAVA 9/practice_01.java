public class practice_01 {
    String name;
    int roll_number;
    int mark;
    void student(){
        System.out.println("Name : " + name);
        System.out.println("ROll Number : " + roll_number);
        System.out.println("Mark : " + mark);
    }
    public static void main(String[] args){
        practice_01 s1 = new practice_01();
        s1.name = "Luffy";
        s1.roll_number = 01;
        s1.mark = 98;
        s1.student();
        
    }  
}

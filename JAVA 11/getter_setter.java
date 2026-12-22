public class getter_setter {
    private String name;
    private int marks;

    //setter method for name
    public void setName(String name){
        this.name = name;
    }
    //getter method 
    public String getName(){
        return name;
    }

    //setter method for age
    public void setMarks(int marks){
        if(marks > 0 && marks <=100){
            this.marks = marks;
        }else{
            System.out.println("Invalid marks");
        }
    }
    public int getMarks(){
        return marks;
    }    
}
class getter_setter_01{
    public static void main(String[] args){
    getter_setter s1 = new getter_setter();
    s1.setName("ABC");
    s1.setMarks(90);
    System.out.println(s1.getName());
    System.out.println(s1.getMarks());

    }
}

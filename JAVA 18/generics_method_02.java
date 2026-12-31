public class generics_method_02 {
    public static <T,U> void display(T id,U name){
        System.out.println("ID : " + id);
        System.out.println("Name : " + name);
    }
    public static void main(String[] args){
        display(78,"Luffy");
        display(79.0,"Zoro");
    }    
}

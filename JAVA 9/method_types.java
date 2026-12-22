public class method_types {
    String place;
    static void Name(){
        System.out.println("I am Luffy.." );
    }
    void display(){
        System.out.println("Welcome to " + place);
    }
        public static void main(String[] args){
            
            //Static method
            method_types.Name();

            //Instance method 
            method_types s1 = new method_types();
            s1.place = "One Piece";
            s1.display();

            method_types s2 = new method_types();
            s2.place = "Leaf Village";
            s2.display();
        }  
}


class OnePiece{
    void display(){
        System.out.println("One Piece is an Anime..");
    }
}
class luffy extends OnePiece{
    void display1(){
        System.out.println("Luffy is the protagonist of One Piece..");
    }
}
class zoro extends luffy{
    void display2(){
        System.out.println("Zoro is a friend of luffy..");
    }
}

public class multi_level {
    public static void main(String[] args){
        
        zoro s1 = new zoro();
        s1.display();
        s1.display1();
        s1.display2();
    }  
}

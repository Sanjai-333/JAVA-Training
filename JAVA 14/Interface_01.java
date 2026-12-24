interface GPS{
    void navigate();
}
interface MusicPlayer{
    void playMusic();
}
class Car implements GPS,MusicPlayer{
    public void navigate(){
        System.out.println("GPS navigation is started..");
    }
    public void playMusic(){
        System.out.println("Music is started..");
    }
}
public class Interface_01 {
    public static void main(String[] args){
        Car s1 = new Car();
        s1.navigate();
        s1.playMusic();
    }  
}

public class area {
    static int areaofrectangle(int length, int breadth){
        return length * breadth;
    }
    public static void main(String[] args){
        int length = 10;
        int breadth = 20;
        int area = areaofrectangle(length,breadth);
        System.out.println("Area : " + area);
    }
}

class over_loading{
    int add(int a, int b){
        return a + b;
    }
    int add(int a,int b, int c){
        return a + b + c;
    }
    double add(double a, double b){
        return a + b;
    }
    double add(double a, double b, double c){
        return a + b + c;
    }
    double add(int a, double b){
        return a + b;
    }
    double add(double b, int a){
        return b + a; 
    }
}
public class overloading {
    public static void main(String[] args){
        over_loading s1 = new over_loading();
        System.out.println(s1.add(5,6));
        System.out.println(s1.add(43,5,2));
        System.out.println(s1.add(23.4,24.44));
        System.out.println(s1.add(31.3,32.4,24.4));
        System.out.println(s1.add(3,23.3));
        System.out.println(s1.add(3.32,23));
    }    
}

class Bank{
    void display1(){
        System.out.println("Bank - We can deposit and withdraw money..");
    }
}
class employee extends Bank{
    void display2(){
        System.out.println("The empoyees are working in the bank..");
    }
}
class users extends Bank{
    void display3(){
        System.out.println("The user deposit and withdraw in their account..");
    }
}

public class hierarchical {
    public static void main(String[] args){

        System.out.println("---Employee---");
        employee s1 = new employee();
        s1.display1();
        s1.display2();
        System.out.println();

        System.out.println("---Users---");
        users s2 = new users();
        s2.display1();
        s2.display3();
    }
    
}

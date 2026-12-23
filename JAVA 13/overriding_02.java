class Payment{
    void pay(String mode, double amount){
        System.out.println("Paying : " + amount + "Via : " + mode);
    }
}
class UpiPayment extends Payment{
    @Override
    void pay(String mode, double amount){
        System.out.printf("Zero-fee UPI %.2f\n" , amount , " " , mode);
    }
}

public class overriding_02 {
    public static void main(String[] args){
        Payment s1 = new UpiPayment();
        s1.pay("G Pay",1000);
    }
    
}

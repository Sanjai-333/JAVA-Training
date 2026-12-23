abstract class Online_Payment{
    double amount;

    Online_Payment(double amount){
        this.amount = amount;
    }
    abstract void payment();
}
class UPI_Payment extends Online_Payment{
    UPI_Payment(){
        super(1000.0);
    }
    @Override
    void payment(){
        System.out.println("Amount : " + amount);
        System.out.println("Amount paid - UPI Payment");
    }
}
class Credit_Card extends Online_Payment{
    Credit_Card(){
        super(10000.0);
    }
    @Override
    void payment(){
        System.out.println("Amount : " + amount);
        System.out.println("Amount paid - Credit Card Payment");
    }
}
class Net_Banking extends Online_Payment{
    Net_Banking(){
        super(1200.0);
    }
    @Override
    void payment(){
        System.out.println("Amount : " + amount);
        System.out.println("Amount paid - Net Banking ");
    }
}

public class online_payment_system{
    public static void main(String[] args){
    UPI_Payment s1 = new UPI_Payment();
    s1.payment();

    System.out.println();
    Credit_Card s2 = new Credit_Card();
    s2.payment();

    System.out.println();
    Net_Banking s3 = new Net_Banking();
    s3.payment();

    }
}
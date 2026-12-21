public class encapsulation {
    //private  - data hiding
    private double balance;
    //Method
    public void deposit(double amount){
        if(amount > 0){
            balance = balance + amount;
            System.out.println("Amount deposited : " + amount);
        }else{
            System.out.println("Invalid deposit amount");
        }
    }  
    public void withdraw(double amount){
        if(amount > 0 && amount<=balance){
            balance = balance - amount;
            System.out.println("Withdraw amount : " + amount);
        }
        else{
            System.out.println("Insufficient amount");
        }
    }
    public void displaybalance(){
        System.out.println("Current balance : " + balance);
    
    }
}
class Main01{
    public static void main(String[] args){
    encapsulation s1 = new encapsulation();
    s1.deposit(1000000);
    s1.withdraw(1000);
    s1.displaybalance();
    }
}

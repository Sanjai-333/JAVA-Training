public class banking_system {

    // Private variables
    private String accountHolder;
    private int accountNumber;
    private double balance;

    public banking_system(String name, int number, double amount) {
        accountHolder = name;
        accountNumber = number;
        balance = amount;
    }

    // Getter method
    public String getAccountHolder() {
        return accountHolder;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    // Setter method
    public void setAccountHolder(String name) {
        accountHolder = name;
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Amount Deposited : " + amount);
        } else {
            System.out.println("Invalid Amount");
        }
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            System.out.println("Amount Withdrawn : " + amount);
        } else {
            System.out.println("Insufficient Balance or Invalid Amount");
        }
    }

    // Display method
    public void display() {
        System.out.println();
        System.out.println("----- Account Details -----");
        System.out.println("Account Holder: " + getAccountHolder());
        System.out.println("Account Number: " + getAccountNumber());
        System.out.println("Balance: " + getBalance());
    }
}
class Main {
    public static void main(String[] args) {

        banking_system s1 = new banking_system("Luffy", 3333, 5000);

        s1.display();

        s1.deposit(20000);

        s1.withdraw(1000);

        s1.setAccountHolder("Luffy");

        s1.display();
    }
}
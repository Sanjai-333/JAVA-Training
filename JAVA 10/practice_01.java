public class practice_01 {
    String Name;
    long acc_num;
    double balance;
    long ph_num;

    void bankdetails(){
        System.out.println("Name : " + Name);
        System.out.println("Account number : " + acc_num);
        System.out.println("Balance : " + balance);
        System.out.println("Mobile number : " + ph_num);  
    }
    public static void main(String[] args){
        practice_01 b1 = new practice_01();
        b1.Name = "Luffy";
        b1.acc_num = 764537252L;
        b1.balance = 1000000.00;
        b1.ph_num = 865346753L;
        b1.bankdetails();
        System.out.println();
        practice_01 b2 = new practice_01();
        b2.Name = "Zoro";
        b2.acc_num = 7474537252L;
        b2.balance = 1320000.00;
        b2.ph_num = 847646753L;
        b2.bankdetails();
    }
    
}

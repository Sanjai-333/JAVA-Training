public class Exc_handling_02 {
    public static void main(String[] args){
        int totalAmount = 5000;
        int quantity = 0;
        try{
            System.out.println("Order process started..");
            try{
                int priceperItem = totalAmount / quantity;
                System.out.println("Price per item : " + priceperItem);
            }
            catch(ArithmeticException e){
                System.out.println("Error : Quantity cannot be zero..");
            }
            System.out.println("Order details checked..");
            int[] orderIds = {1,2,3};
            System.out.println("Order ID : " + orderIds[4]); 
        }catch(Exception e){
            System.out.println("Error : unable to process the order");
        }
        System.out.println("Application completed..");

    }
}

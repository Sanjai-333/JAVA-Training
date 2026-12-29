import java.util.*;
public class collections_05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the numbers : ");
        String input = sc.nextLine();
        String[] numbers = input.split(" ");
        boolean hasInvalidInput = false;
        List<Integer> validNumbers = new ArrayList<>();

        for(String num : numbers){
            try{
                validNumbers.add(Integer.parseInt(num));
            }
            catch(NumberFormatException e){
                hasInvalidInput = true;
            }
        }
        if(validNumbers.isEmpty()){
            System.out.println("No valid integers..");
        }
        else{
            double sum = 0;
            for(int n : validNumbers){
                sum += n;
            }
            double average = sum / validNumbers.size();
            System.out.println("Average : " + average);
        }
        sc.close();
    }
}

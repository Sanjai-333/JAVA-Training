public class salary{
    double highestsalary(double[] salaries){
        double max = salaries[0];

        for(int i = 1; i<salaries.length;i++){
            if(salaries[i] > max){
                max = salaries[i];
            }
        }
        return max;
    }
    public static void main(String[] args){
        salary find = new salary();
        double[] salaries = {5342.35,2525.53,2562.53};
        double highest = find.highestsalary(salaries);
        System.out.println("Highest Salary : " + highest);
        
    }
}
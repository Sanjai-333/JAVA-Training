public class array_01 {
    public static void main(String[] args){
        //Method 1
        int[] a = {21,32,53};
        
        System.out.println("Method 1 ");
        for(int i = 0; i < a.length;i++){
            System.out.println(a[i]);
        }
        //Method 2
        int[] b = new int[3];
        b[0]=13;
        b[1]=67;
        b[2]=89;

        System.out.println("Method 2 ");
        for(int i = 0; i < b.length;i++){
            System.out.println(b[i]);
        }
    }   
}


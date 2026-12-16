public class String_07 {
    public static void main(String[] args){
        String str = "Java Java Java";

        System.out.println(str.replace("Java","Python"));
        System.out.println(str.replaceFirst("Java","Python"));
        System.out.println(str.replaceAll("Java","Python"));

    }
    
}

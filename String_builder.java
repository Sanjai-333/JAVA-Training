public class String_builder {
    public static void main(String[] args){
        StringBuilder sb = new StringBuilder("Hello");
        
        sb.append(" JAVA");
        System.out.println(sb);

        sb.insert(6," hii");
        System.out.println(sb);

        sb.delete(5,6);
        System.out.println(sb);

        sb.deleteCharAt(2);
        System.out.println(sb);

        sb.replace(1,4,"asd");
        System.out.println(sb);

        sb.reverse();
        System.out.println(sb);

        System.out.println(sb.length());

        System.out.println(sb.charAt(1));

        System.out.println(sb.capacity());

        sb.setCharAt(3,'s');
        System.out.println(sb);

    }
}


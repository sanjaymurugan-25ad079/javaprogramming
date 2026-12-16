public class stringBuilder {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Hello");
        sb.append(" World");
        System.out.println(sb.toString());

        sb.insert(5, ",");
        System.out.println(sb.toString());

        sb.replace(0, 5, "Hi");
        System.out.println(sb.toString());

        sb.delete(2, 7);
        System.out.println(sb.toString());

        sb.deleteCharAt(2);
        System.out.println(sb.toString());

        sb.reverse();
        System.out.println(sb.toString());

        sb.setCharAt(0, 'H');
        System.out.println(sb.toString());
    }
}
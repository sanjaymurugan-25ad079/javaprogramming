import java.util.HashSet;

public class hashset {
    public static void main(String[] args) {
        HashSet<Integer>number=new HashSet<>();
        number.add(10);
        number.add(40);
        number.add(30);
        number.add(20);
        number.add(90);
        number.add(10);
        System.out.println("number");
        System.out.println(number.size());
    }
}

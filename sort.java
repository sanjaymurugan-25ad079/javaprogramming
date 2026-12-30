import java.util.ArrayList;
import java.util.Collections;

public class sort {
    public static void main(String[] args){
        ArrayList<Integer> marks = new ArrayList<>();
        marks.add(87);
        marks.add(88);
        marks.add(90);
        marks.add(12);
        marks.add(24);

        Collections.sort(marks);
        System.out.println("Ascending order");
        System.out.println(marks);

        Collections.sort(marks, Collections.reverseOrder());
        System.out.println("Descending order");
        System.out.println(marks);


    }
}

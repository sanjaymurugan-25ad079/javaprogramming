import java.util.ArrayList;
import java.util.Iterator;

public class iterator {
    public static void main(String[]args){
        ArrayList<String> students = new ArrayList<>();
        students.add("babu");
        students.add("mk");
        students.add("raghul");
        students.add("fc");

        Iterator<String>itr = students.iterator();
        while (itr.hasNext()){
            String names = itr.next();
            if(names.equals("babu")){
                itr.remove();
            }
            
        }
        System.out.println("Update Students list");
        System.out.print(students);
         
    }
}

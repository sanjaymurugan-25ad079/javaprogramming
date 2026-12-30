 import java.util.ArrayList;
import java.util.Iterator;

public class litr {
    public static void main(String[]args){
        ArrayList<String> subjects = new ArrayList<>();
        subjects.add("python");
        subjects.add("tamil");
        subjects.add("english");
        subjects.add("c"); 
        subjects.add("maths");

         Iterator<String>itr = subjects.iterator();
        while (itr.hasNext()){
            String names = itr.next();
            if(names.equals("python")){
                itr.remove();
            }
            
        }
        System.out.println("Update Subjects list");
        System.out.print(subjects);
         
    }
}
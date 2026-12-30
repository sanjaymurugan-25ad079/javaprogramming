import java.util.HashSet;

public class has {
    public static void main(String[] args) {
        HashSet<String>courses=new HashSet<>();
        courses.add("python");
        courses.add("c++");
        courses.add("r");
        courses.add("ai");
        System.out.println("Is java avalible?" + courses.contains("java"));
        courses.remove("ai");
        System.out.println("Courses: " + courses);
        System.out.println("Total coures: " + courses.size());


        
    }
}

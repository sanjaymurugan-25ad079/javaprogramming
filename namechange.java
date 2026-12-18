 
class Student {
    String name;
}

public class Main {

    static void changename(Student s) {
        s.name = "xyz";
    }

    public static void main(String[] args) {

        Student s1 = new Student();
        s1.name = "ABC";

        System.out.println("Before: " + s1.name);

        changename(s1);

        System.out.println("After: " + s1.name);
    }
}


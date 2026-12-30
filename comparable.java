import java.util.ArrayList;
import java.util.Collections;

public class comparable {
    static class Student implements Comparable<Student> {
        int id;
        String name;
        int marks;
        Student(int id, String name, int marks) {
            this.id = id;
            this.name = name;
            this.marks = marks;
        }
        public int compareTo(Student s) {
            return this.marks - s.marks;
        }
    }
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student(101, "sudhan", 100));
        students.add(new Student(103, "mk", 99));
        students.add(new Student(102, "babu", 98));
        students.add(new Student(100, "stefin", 95));
        Collections.sort(students);
        System.out.println("Students sorted by marks");
        for (Student s : students) {
            System.out.println(s.id + " " + s.name + " " + s.marks);
        }
    }
}

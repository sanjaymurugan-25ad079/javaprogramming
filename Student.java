
 public class Student {
    String studentName;
    int rollNo;
    int mark;

    // Instance method to display student details
    void displayDetails() {
        System.out.println("Student Name: " + studentName);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Mark: " + mark);
    }

    public static void main(String[] args) {
        
        Student s1 = new Student();

        
        s1.studentName = "Arun";
        s1.rollNo = 101;
        s1.mark = 95;

        
        s1.displayDetails();
    }
}

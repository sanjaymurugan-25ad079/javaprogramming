public class displaymarks {
    private int marks = 90;

    public void displayMarks() {
        System.out.println("displaymark:" + marks);
    }

    public static void main(String[] args) {
        displaymarks s1 = new displaymarks();
        s1.displayMarks();
    }
}
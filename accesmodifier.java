public class accesmodifier {
    private int salary = 30000;
    int age =20;
    protected String dept ="IT";
    public String name = "XYZ";
    public void displayDetails() {
        System.out.println("Salary: " + salary);
    }


    public static void main(String[] args){
        accesmodifier e = new accesmodifier();
        e.displayDetails();
        System.out.println("Name" +e.name);
        System.out.println("Age" +e.age);
        System.out.println("Depertment:" +e.dept);
    }
}

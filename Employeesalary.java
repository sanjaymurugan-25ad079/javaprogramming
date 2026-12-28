 import java.util.Scanner;
public class Employeesalary {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter employee name: ");
            String name = sc.nextLine().trim();
            try {
                name.charAt(0);
                System.out.print("Enter basic salary: ");
                double basicSalary = Double.parseDouble(sc.nextLine().trim());
                System.out.print("Enter bonus: ");
                double bonus = Double.parseDouble(sc.nextLine().trim());
                if (basicSalary < 0 || bonus < 0) {
                    throw new IllegalArgumentException("Salary and bonus cannot be negative.");
                }
                double finalSalary = basicSalary + bonus;
                System.out.println("Employee Name: " + name);
                System.out.println("Final Salary: " + finalSalary);
            } catch (StringIndexOutOfBoundsException e) {
                System.out.println("Invalid employee details: name cannot be empty.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Salary and bonus must be numbers.");
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid employee details: " + e.getMessage());
            }
        }
    }
}    
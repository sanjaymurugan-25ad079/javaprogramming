 import java.util.*;
class Employee implements Comparable<Employee> {
    int id;
    String name;
    int salary;
    Employee(int id, String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    public int compareTo(Employee employee) {
        return Integer.compare(this.salary, employee.salary);
    }
}
public class Int {
    public static void main(String[] args) {
        ArrayList<Employee> employees = new ArrayList<>();
        employees.add(new Employee(1, "Alice", 85000));
        employees.add(new Employee(2, "Bob", 92000));
        Collections.sort(employees);
        for (Employee employee : employees) {
            System.out.println(employee.name + " - " + employee.salary);
        }
    }
}





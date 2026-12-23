 class Employee {

    String employeeName;
    double basicSalary;
    double highSalary;


    Employee(String employeeName, double basicSalary, double highSalary) {
        this.employeeName = employeeName;
        this.basicSalary = basicSalary;
        this.highSalary = highSalary;
    }

    
    void displayDetails() {
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("High Salary: " + highSalary);
    }

    public static void main(String[] args) {

        Employee emp = new Employee("John", 25000, 50000);

        emp.displayDetails();
    }
}
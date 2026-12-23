public class multilevel {

    String name = "Raju";
    int emp_id = 79;
    String salary = "50000";

    void displayEmployee() {
        System.out.println("Name: " + name);
        System.out.println("Employee ID: " + emp_id);
        System.out.println("Salary: " + salary);
    }

    public static void main(String[] args) {
        developer d = new developer();
        d.displayEmployee();
        d.display();
        d.displayDeveloper();
    }
}

class manager extends multilevel {
    void display() {
        System.out.println("manager");
    }
}

class developer extends manager {
    void displayDeveloper() {
        System.out.println("developer");
    }
}



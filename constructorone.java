public class constructorone {
    String name;
    int age;
    String department;

    constructorone() {
        name = "unknown";
        age = 0;
        department = "not assign";
    }

    constructorone(String n) {
        name = n;
        age = 20;
        department = "CS";
    }

    constructorone(String n, int a) {
        name = n;
        age = a;
        department = "not assign";
    }

    constructorone(String n, int a, department d){
        name = n;
        age = a;
        department = d;
    }

    void displayed(){
        System.out.println(name);
        System.out.println(age);
        System.out.println(department);
    }


}



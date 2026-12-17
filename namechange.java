public class namechange {
    string name;

}
public class Main {
    static void changename(student s){
        s.name="xyz"
    }
    public static  void main(String[] args){
        student s1= new student();
        s1.nam="ABC";
        System.out.println("before:" + s1.name);
        changename(s1);
        System.out.println("After:" + s1.name);
    }
}


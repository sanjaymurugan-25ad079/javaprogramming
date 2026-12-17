public class instance {
    String name;


    static void studentname(){
        System.out.println("sanjay");
        
    }
    void staffname(){
        System.out.println("staff name;" + name);
    }
    public static void main(String[] args) {
         instance.studentname();
         instance s1 = new instance();
         s1.name="SATHEESH";
         s1.staffname();
    }
}
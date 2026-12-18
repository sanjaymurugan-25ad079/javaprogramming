public class bankdetails {
    String name;
    long accno;
    double balance;

    void details(){
        System.out.println("acc holder name:" +name);
        System.out.println("accno:" +accno  );
        System.out.println("acc balance:+ acc balance");


    }
    public static void main(String[] args){
        bankdetails s1=new bankdetails();
        s1.name="sanjay";
        s1.accno=123456789;
        s1.balance=987654;
        s1.details();
    }
} 

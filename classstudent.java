public class classstudent {
    String name ="ABC";
    void display(){
        System.out.println(name);
    }

    void show(classstudent s){
        s.display();

    }
    void callDisplay(){
        show(this);
    }

    public class Main{
        public static void main(String[] args){
            classstudent s1 = new classstudent();
            s1.callDisplay();
        }
    }
}

public class displaymarks {
    private int marks = 90;
    public void displaymarks(){
        System.out.println("displaymark:" + marks);
    }
}
class main{
    public  static void main(String[] args){
        displaymarks s1 = new displaymarks();
        s1.displaymarks();
    }
}
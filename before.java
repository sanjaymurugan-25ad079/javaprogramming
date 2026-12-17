public class before {
    static void changes(int x){
        x=30;
        System.out.println("Inside Method:" +x);
    }
    public static void main(String[] args){
        int a=20;
        System.out.println("Before Method:" +a);
        changes(a);
        System.out.println("After Method:" +a);
    } 
}

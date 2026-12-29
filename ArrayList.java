public class ArrayList {
    public static void main(String[]args){
        java.util.ArrayList<Integer>marks=new java.util.ArrayList<>();
        marks.add(80);
        marks.add(90);
        marks.add(70);
        marks.add(60);

        System.out.println("Student marks:" + marks);
        System.out.println("total student counts" + marks.size());
    }
}

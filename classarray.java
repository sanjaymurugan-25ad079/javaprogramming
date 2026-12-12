public class classarray {
    public static void main(String[] args) {
        int[] numbers={1,2,3,4,5};
        System.out.println("method 1:");
        for(int i=0;i<numbers.length;i++){
            System.out.println(numbers[i]);
        }
        System.out.println("method 2:");
        int[] b = new int[3];
        b[0] = 10;
        b[1] = 20;
        b[2] = 30;
        for(int  i=0;i<b.length;i++){
            System.out.println(b[i]);
        }
    }
}
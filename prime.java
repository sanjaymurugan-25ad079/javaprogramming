import java.io.InputStream;

import java.util.Scanner;
public class prime {

     public static void main(String[] args) {
        Scanner sc = new(System.in);
        System.out.print("Enter a number: ");
         int n= sc.nextInt();

         boolean is Prime= true;
         if (n<=1) {
            isPrime =false;

            
         }else{
            for(int i=2; i<n; i++){
                if(n%i==0){
                    isPrime=false;
                    break;
                }
            }
         }
         if (isPrime){
            System.out.println(n + " is a prime number.");
         } else {
            System.out.println(n + " is not a prime number.");
         }
         sc.close(); 
         
     }

      
     
 }
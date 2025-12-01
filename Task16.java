import java.util.Scanner;

public class Task16 {
     public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         System.out.print("Enter a number: ");
         int number = sc.nextInt();
         int digits = (number == 0) ? 1 : 0;
         int temp = Math.abs(number);

         while (temp > 0) {
             digits++;
             temp /= 10;
         }

         System.out.println("Number of digits: " + digits);
         sc.close();
     }
 }
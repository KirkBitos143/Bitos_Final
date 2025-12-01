import java.util.Scanner;

public class Task15 {
     public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         int[] numbers = new int[5];

         System.out.println("Enter 5 numbers:");
         for (int i = 0; i < 5; i++) {
             numbers[i] = sc.nextInt();
         }

         System.out.print("Numbers greater than 50: ");
         for (int n : numbers) {
             if (n > 50) System.out.print(n + " ");
         }
         System.out.println();
         sc.close();
     }
 }
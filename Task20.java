
public class Task20 {
     public static void main(String[] args) {
         int[] arr = {10, 22, 35, 40, 18};
         System.out.print("Even numbers greater than 20: ");
         for (int n : arr) {
             if (n % 2 == 0 && n > 20) {
                 System.out.print(n + " ");
             }
         }
         System.out.println();
     }
 }
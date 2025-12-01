
public class Task12 {
     public static void main(String[] args) {
        int[] arr = {7, 2, 7, 4, 7, 5, 1};
         int valueToCheck = 7;
         int count = 0;

        for (int n : arr) {
             if (n == valueToCheck) count++;
         }

         if (count >= 3) {
             System.out.println(valueToCheck + " appears at least 3 times.");
         } else {
             System.out.println(valueToCheck + " does not appear at least 3 times.");
         }
     }
 }
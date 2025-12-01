
public class Task17 {
     public static void main(String[] args) {
         int[] arr = {10, 5, 8, 12, 7};
         int highest = Integer.MIN_VALUE;
         int secondHighest = Integer.MIN_VALUE;

         for (int n : arr) {
             if (n > highest) {
                 secondHighest = highest;
                 highest = n;
             } else if (n > secondHighest && n != highest) {
                 secondHighest = n;
             }
         }

         System.out.println("Second highest number: " + secondHighest);
     }
 }
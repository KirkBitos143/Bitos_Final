
public class Task_6
 {
    public static void main(String[] args) {
        int[] arr = {12, 5, 8, 21, 3, 14};
        int sum = 0;
        int count = 0;

        for (int num : arr) {
            if (num % 2 != 0) { // Check if the number is odd
                sum += num;      // Add to sum
                count++;         // Increment odd number count
            }
        }

        if (count > 0) {
            double average = (double) sum / count; // Compute average
            System.out.println("Average of odd numbers: " + average);
        } else {
            System.out.println("No odd numbers in the array.");
        }
    }
}
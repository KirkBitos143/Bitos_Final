
/**
 * Write a description of class smallest_largest here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class TAsk_4
 {
    public static void main(String[] args) {
        int[] arr = {12, 5, 8, 21, 3, 14};

        // Initialize min and max with the first element of the array
        int min = arr[0];
        int max = arr[0];

        // Loop through the array starting from the first element
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        System.out.println("Smallest number: " + min);
        System.out.println("Largest number: " + max);
    }
}
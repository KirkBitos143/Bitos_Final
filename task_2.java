
/**
 * Write a description of class h here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class task_2
 {
    public static void main(String[] args) {
        // Example array of 10 integers
        int[] numbers = {7, 3, 7, 1, 5, 7, 2, 4, 7, 6};
        int count = 0;

        // Loop through the array
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == 7) {
                count++; // Increment counter when 7 is found
            }
        }

        System.out.println("The number 7 appears " + count + " times.");
    }
}
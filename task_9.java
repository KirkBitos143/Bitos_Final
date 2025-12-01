
import java.util.Scanner;

public class task_9
 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int sum = 0;
        int input;

        System.out.println("Enter numbers to add (enter 0 to stop):");

        // Keep looping until the user enters 0
        while (true) {
            input = scanner.nextInt(); // Read user input

            if (input == 0) {
                break; // Exit the loop if input is 0
            }

            sum += input; // Add input to sum
        }

        System.out.println("The sum of all numbers entered: " + sum);
        scanner.close();
    }
}
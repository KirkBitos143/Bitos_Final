
/**
 * Write a description of class bitos here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;

public class task_1
 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = 0;

        // Keep asking until the user enters a number between 1 and 100
        while (number < 1 || number > 100) {
            System.out.print("Enter a number between 1 and 100: ");
            
            if (scanner.hasNextInt()) {
                number = scanner.nextInt();

                if (number < 1 || number > 100) {
                    System.out.println("Invalid input. Number must be between 1 and 100.");
                }
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next(); // Clear invalid input
            }
        }

        System.out.println("You entered a valid number: " + number);
        scanner.close();
    }
}
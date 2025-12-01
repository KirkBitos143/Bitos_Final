
public class Task_5
 {
    public static void main(String[] args) {
        int[] arr = {12, 5, 8, 21, 3, 14};
        int target = 8; // The value we are searching for
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                found = true;
                System.out.println("Value " + target + " found at index " + i);
                break; // Exit the loop immediately
            }
        }

        if (!found) {
            System.out.println("Value " + target + " not found in the array.");
        }
    }
}
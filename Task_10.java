public class Task_10
 {
    public static void main(String[] args) {
        int[] arr = {3, 7, 5, 8, 12, 9};
        int index = -1; // Initialize with -1 to indicate "not found"

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) { // Check if the number is even
                index = i;          // Store the index
                break;              // Stop the loop
            }
        }

        if (index != -1) {
            System.out.println("The first even number is at index: " + index);
        } else {
            System.out.println("No even number found in the array.");
        }
    }
}

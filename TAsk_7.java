
public class TAsk_7
 {
    public static void main(String[] args) {
        int[] arr = {12, -5, 8, -21, 3, -14};

        for (int i = 0; i < arr.length; i++) {
            arr[i] = Math.abs(arr[i]); // Convert to positive
        }

        // Print the updated array
        System.out.print("Array with positive values: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
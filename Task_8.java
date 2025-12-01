
public class Task_8
 {
    public static void main(String[] args) {
        int[] arrayA = {1, 2, 3, 4, 5};
        int[] arrayB = new int[arrayA.length]; // Create array B with same size

        for (int i = 0; i < arrayA.length; i++) {
            arrayB[i] = arrayA[i]; // Copy each element
        }

        // Print arrayB
        System.out.print("Array B: ");
        for (int num : arrayB) {
            System.out.print(num + " ");
        }
    }
}
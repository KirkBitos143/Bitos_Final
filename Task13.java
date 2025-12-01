public class Task13 {
     public static void main(String[] args) {
         int[] grades = {90, 60, 80, 40, 75};
         int passed = 0;
         int failed = 0;

         for (int g : grades) {
             if (g >= 75) passed++;
             else failed++;
         }

         System.out.println("Passed: " + passed + ", Failed: " + failed);
     }
}
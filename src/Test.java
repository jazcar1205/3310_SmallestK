import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.Arrays;

public class Test {
    public static void main(String[] args) {
        // Instantiate all three sorting/selection classes
        MergeSort mergeSorter = new MergeSort();
        QuickSort quickSorter = new QuickSort();
        MedianOfMedians mmSelector = new MedianOfMedians();

        Scanner userInput = new Scanner(System.in);

        // Get k value from user once
        System.out.print("Enter the value of k to find: ");
        int k = userInput.hasNextInt() ? userInput.nextInt() : 0;

        try {
            // Using the filename "testcases" as seen in your project structure
            File file = new File("testcases.txt");
            Scanner fileScanner = new Scanner(file);

            System.out.println("\n--- Comparing MergeSort, QuickSort, and Median of Medians for k=" + k + " ---");
            // Adjusted table formatting for three columns
            System.out.printf("%-30s | %-12s | %-12s | %-12s%n", "Input Array", "MergeSort", "QuickSort", "MM Select");
            System.out.println("---------------------------------------------------------------------------------------");

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine().trim();
                if (line.isEmpty()) continue;

                // Parse the array from bracketed format [1, 2, 3]
                String cleaned = line.replace("[", "").replace("]", "").replace(" ", "");
                if (cleaned.isEmpty()) continue;

                String[] parts = cleaned.split(",");
                int[] A = new int[parts.length];
                for (int i = 0; i < parts.length; i++) {
                    A[i] = Integer.parseInt(parts[i]);
                }

                // Create independent copies so one algorithm doesn't affect another
                int[] mergeInput = Arrays.copyOf(A, A.length);
                int[] quickInput = Arrays.copyOf(A, A.length);
                int[] mmInput = Arrays.copyOf(A, A.length);

                String mergeResult, quickResult, mmResult;

                // 1. Run MergeSort
                try {
                    mergeResult = String.valueOf(mergeSorter.findKthSmallest(mergeInput, k));
                } catch (Exception e) { mergeResult = "Error"; }

                // 2. Run QuickSort
                try {
                    quickResult = String.valueOf(quickSorter.findKthSmallest(quickInput, k));
                } catch (Exception e) { quickResult = "Error"; }

                // 3. Run Median of Medians
                try {
                    mmResult = String.valueOf(mmSelector.findKthSmallest(mmInput, k));
                } catch (Exception e) { mmResult = "Error"; }

                // Print row results
                System.out.printf("%-30s | %-12s | %-12s | %-12s%n",
                        Arrays.toString(A), mergeResult, quickResult, mmResult);
            }
            fileScanner.close();

        } catch (FileNotFoundException e) {
            System.err.println("Error: File 'testcases' not found.");
        } finally {
            userInput.close();
        }
    }
}
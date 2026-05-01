import java.util.Arrays;
import java.util.Random;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AlgorithmExperiment {

    private static final int M_TRIALS = 50;
    private static final int START_N = 100;
    private static final int SWITCH_POINT = 3276800;
    private static final int MAX_N = 1000000000;

    public static void main(String[] args) {
        MergeSort mergeSort = new MergeSort();
        QuickSort quickSort = new QuickSort();
        MedianOfMedians mmSelect = new MedianOfMedians();
        Random rand = new Random();

        // Matching your image format header
        System.out.printf("%-15s | %-18s | %-18s | %-18s%n", "n", "MergeSort (ns)", "QuickSort (ns)", "MM Select (ns)");
        System.out.println("---------------------------------------------------------------------------------------");

        for (int n = START_N; n <= MAX_N; ) {
            int[] baseArray = new int[n];
            for (int i = 0; i < n; i++) {
                baseArray[i] = rand.nextInt(n * 2);
            }

            int k = n / 2;

            // Run 50 trials silently to calculate the trimmed average
            long avgMerge = runAndCalculate(mergeSort, baseArray, k);
            long avgQuick = runAndCalculate(quickSort, baseArray, k);
            long avgMM = runAndCalculate(mmSelect, baseArray, k);

            // Output the summary row matching your image's clean style
            System.out.printf("%-15d | %-18d | %-18d | %-18d%n", n, avgMerge, avgQuick, avgMM);

            // Update logic: *2 until 1,638,400, then +1
            if (n < SWITCH_POINT) {
                n *= 2;
            } else {
                n += 1;
            }
        }
    }

    private static long runAndCalculate(Object algorithm, int[] baseArray, int k) {
        List<Long> times = new ArrayList<>();

        for (int i = 0; i < M_TRIALS; i++) {
            int[] testArray = Arrays.copyOf(baseArray, baseArray.length);
            long startTime = System.nanoTime();

            if (algorithm instanceof MergeSort) ((MergeSort) algorithm).findKthSmallest(testArray, k);
            else if (algorithm instanceof QuickSort) ((QuickSort) algorithm).findKthSmallest(testArray, k);
            else if (algorithm instanceof MedianOfMedians) ((MedianOfMedians) algorithm).findKthSmallest(testArray, k);

            long endTime = System.nanoTime();
            times.add(endTime - startTime);
        }

        Collections.sort(times);
        long sum = 0;
        // Trim xw and xb
        for (int i = 1; i < times.size() - 1; i++) {
            sum += times.get(i);
        }
        return sum / (M_TRIALS - 2);
    }
}
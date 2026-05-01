public class QuickSort {

    /**
     * Finds the kth smallest element using Quicksort.
     * Time Complexity: O(n log n) average, O(n^2) worst case.
     */
    public int findKthSmallest(int[] A, int k) {
        if (A == null || A.length == 0) {
            throw new IllegalArgumentException("Array is empty");
        }
        if (k < 1 || k > A.length) {
            throw new IllegalArgumentException("k is out of bounds");
        }

        // Run the sort
        quickSort(A, 0, A.length - 1);

        // Return the element at k-1
        return A[k - 1];
    }

    private void quickSort(int[] A, int p, int q) {
        if (p < q) {
            int pivotIndex = partition(A, p, q);
            quickSort(A, p, pivotIndex - 1);
            quickSort(A, pivotIndex + 1, q);
        }
    }

    private int partition(int[] A, int low, int high) {
        int pivot = A[low];
        int j = low;

        for (int i = low + 1; i <= high; i++) {
            if (A[i] < pivot) {
                j++;
                swap(A, i, j);
            }
        }

        // Final swap to put pivot in its correct sorted spot
        swap(A, low, j);

        return j; // final pivot position
    }

    private void swap(int[] A, int i, int j) {
        int temp = A[i];
        A[i] = A[j];
        A[j] = temp;
    }
}
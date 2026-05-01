import java.util.Arrays;

public class MedianOfMedians {

    public int findKthSmallest(int[] A, int k) {
        if (A == null || A.length == 0 || k < 1 || k > A.length) {
            throw new IllegalArgumentException("Invalid input or k out of bounds.");
        }
        return select(A, 0, A.length - 1, k);
    }

    private int select(int[] A, int low, int high, int k) {
        if (low == high) return A[low];

        int pivotValue = getMedianOfMedians(A, low, high);

        for (int i = low; i <= high; i++) {
            if (A[i] == pivotValue) {
                swap(A, i, low);
                break;
            }
        }

        int pivotIndex = partition(A, low, high);
        int rank = pivotIndex - low + 1;

        if (k == rank) {
            return A[pivotIndex];
        } else if (k < rank) {
            return select(A, low, pivotIndex - 1, k);
        } else {
            return select(A, pivotIndex + 1, high, k - rank);
        }
    }

    private int getMedianOfMedians(int[] A, int low, int high) {
        int n = high - low + 1;
        if (n <= 5) {
            Arrays.sort(A, low, high + 1);
            return A[low + (n - 1) / 2];
        }

        int current = low;
        for (int i = low; i <= high; i += 5) {
            int end = Math.min(i + 4, high);
            Arrays.sort(A, i, end + 1);
            int medianPos = i + (end - i) / 2;
            swap(A, current, medianPos);
            current++;
        }

        return select(A, low, current - 1, (current - low) / 2 + 1);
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
        swap(A, low, j);
        return j;
    }

    private void swap(int[] A, int i, int j) {
        int temp = A[i];
        A[i] = A[j];
        A[j] = temp;
    }
}

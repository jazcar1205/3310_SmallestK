public class MergeSort {
    private int[] temp;

    public void sort(int[] A) {
        if (A == null || A.length <= 1) return;
        this.temp = new int[A.length];
        mergeSort(A, 0, A.length - 1);
    }

    private void mergeSort(int[] A, int low, int high) {
        if (low < high) {
            int mid = low + (high - low) / 2;

            mergeSort(A, low, mid);
            mergeSort(A, mid + 1, high);

            merge(A, low, mid, high);
        }
    }

    private void merge(int[] A, int low, int mid, int high) {
        int i = low;
        int j = mid + 1;
        int k = low;

        while (i <= mid && j <= high) {
            if (A[i] <= A[j]) {
                temp[k] = A[i];
                i++;
            } else {
                temp[k] = A[j];
                j++;
            }
            k++;
        }

        while (i <= mid) {
            temp[k] = A[i];
            i++;
            k++;
        }

        while (j <= high) {
            temp[k] = A[j];
            j++;
            k++;
        }

        for (int p = low; p <= high; p++) {
            A[p] = temp[p];
        }
    }

    public int findKthSmallest(int[] A, int k) {
        if (A == null || A.length == 0) {
            throw new IllegalArgumentException("Array is empty");
        }
        if (k < 1 || k > A.length) {
            throw new IllegalArgumentException("k is out of bounds");
        }

        sort(A);

        return A[k - 1];
    }
}
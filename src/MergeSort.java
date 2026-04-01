public class MergeSort {
    public static void mergeSort(int[] A) {
        int n = A.length;;
        int[] temp = new int[n]; // Temporary space for merging
        int currSize = 1; // Subarray size starts at 1

        // Iteratively merge subarrays of increasing sizes
        while (currSize < n) {
            int leftStart = 0;
            while (leftStart < n - 1) {
                // Determine boundaries for current merge
                int mid = Math.min(leftStart + currSize - 1, n - 1);
                int rightEnd = Math.min(leftStart + 2*currSize - 1, n - 1);
                merge(A, temp, leftStart, mid, rightEnd);
                leftStart = leftStart + 2*currSize; // Jump to next pair
            }
            currSize = 2*currSize;
        }
    }

    private static void merge(int[] A, int [] temp, int left, int mid, int right) {
        int i = left;
        int j = mid + 1;
        int k = left;

        while (i <= mid && j <= right) {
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

        while (j <= right) {
            temp[k] = A[j];
            j++;
            k++;
        }

        for (i = left; i <= right; i++) {
            A[i] = temp[i];
        }
    }
}

public class ShellSort {
    public static void shellSort(int[] A) {
        int n = A.length;
        int h = 1;

        // Initialize gap
        while (h < n/3) {
            h = 3 * h + 1;
        }

        while (h >= 1) {
            // Perform a "gapped" insertion sort for current gap h
            for (int i = h; i < n; i++) {
                int j = i;

                // Swap elements if they are out of order across the gap
                while (j >= h && A[j] < A[j - h]) {
                    int temp = A[j];
                    A[j] = A[j - h];
                    A[j - h] = temp;
                    j -= h;
                }
            }
            h = h / 3; // Reduce gap size
        }
    }
}

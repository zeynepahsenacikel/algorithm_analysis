public class QuickSort {
    public static void quickSort(int[] A, int low, int high) {
        // Initialize a stack for iterative processing
        int stackSize = high - low + 1;
        int[] stack = new int[stackSize];
        int top = -1;
        // Push initial low and high boundaries
        stack[++top] = low;
        stack[++top] = high;

        while (top >= 0) {
            // Pop high and low boundaries for current segment
            high = stack[top--];
            low = stack[top--];

            // Rearrange array and find pivot position
            int pivot = partition(A, low, high);

            // If there are elements on the left of pivot, push to stack
            if (pivot - 1 > low) {
                stack[++top] = low;
                stack[++top] = pivot - 1;
            }

            // If there are elements on the right of pivot, push to stack
            if (pivot + 1 < high) {
                stack[++top] = pivot + 1;
                stack[++top] = high;
            }
        }
    }

    private static int partition(int[] A, int low, int high) {
        int pivot = A[high]; // Standard choice: last element as pivot
        int i = low - 1;

        for (int j = low; j < high; j++) {
            // If current element is smaller or equal to pivot, swap it to the left
            if (A[j] <= pivot) {
                i++;
                int temp = A[i];
                A[i] = A[j];
                A[j] = temp;
            }
        }

        // Place the pivot in its correct final position
        int temp = A[i + 1];
        A[i + 1] = A[high];
        A[high] = temp;

        return i + 1;
    }
}

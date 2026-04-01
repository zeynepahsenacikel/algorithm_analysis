public class InsertionSort {
    public static void insertionSort(int[] A) {
        // Iterate through the array starting from the second element
        for (int j = 1; j < A.length; j++) {
            int key = A[j]; // The current element to be positioned in the sorted part of the array
            int i = j - 1; // Initialize 'i' to the index of the element immediately to the left of 'key'

            while (i >= 0 && A[i] > key) {
                // Shift the larger element to the right
                A[i + 1] = A[i];
                i--;
            }

            A[i + 1] = key;
        }
    }
}

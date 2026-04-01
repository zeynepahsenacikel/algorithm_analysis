public class RadixSort {
    public static void radixSort(int[] A) {
        int max = getMax(A); // Find the largest number to know digit count
        int d = numOfDigits(max);
        // Sort the array digit by digit (from least to most significant)
        for (int pos = 1; pos <= d; pos++) {
            A = countingSort(A, pos);
        }
    }

    private static int[] countingSort(int[] A, int pos) {
        int size = A.length;
        int [] count = new int[10]; // 10 possible digits (0-9)
        int [] output = new int[size];

        for (int i = 0; i < size; i++) {
            int digit = getDigit(A[i], pos);
            count[digit]++;
        }

        // Transform counts into positions
        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }

        // Build the output array using the digit positions
        for (int i = size - 1; i >= 1; i--) { // Start from end to ensure stability
            int digit = getDigit(A[i], pos);
            count[digit]--;
            output[count[digit]] = A[i];
        }
        System.arraycopy(output, 0, A, 0, size); // Copy sorted values back
        return A;
    }

    private static int getDigit(int number, int pos) {
        int divisor = 1;
        for (int i = 1; i < pos; i++) {
            divisor *= 10;
        }
        return (number / divisor) % 10;
    }

    private static int getMax(int[] A) {
        int max = A[0];
        for (int x: A) {
            if (x > max) {
                max = x;
            }
        }
        return max;
    }

    private static int numOfDigits(int n) {
        if (n == 0) {
            return 1;
        }
        int d = 0;
        while (n > 0) {
            d++;
            n /= 10;
        }
        return d;
    }
}

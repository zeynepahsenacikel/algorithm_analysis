import java.io.*;
import java.util.*;

public class DataReader {

    //read first n rows of cvs file and return them
    public static int[] loadVolumes(String filePath, int n) throws IOException {
        List<Integer> volumes = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(filePath));
        String line = br.readLine(); // Skip the header row of CSV

        while ((line = br.readLine()) != null && volumes.size() < n) {
            String[] split = line.split(",");
            if (split.length >= 6) {
                try {
                    // Extract 'Volume' from the 6th column (index 5)
                    int vol = Integer.parseInt(split[5].trim());
                    volumes.add(vol);
                } catch (NumberFormatException e) {
                    //Skip invalid data
                }
            }
        }
        
        br.close();

        int [] arr = new int[volumes.size()];
        for (int i = 0; i <arr.length; i++) {
            arr[i] = volumes.get(i);
        }
        return arr;
    }

    //copy array -> do not damage original array
    public static int[] copyArray(int[] arr) {

        return Arrays.copyOf(arr, arr.length);
    }

    //copy first n rows of file
    public static int[] copyArray(int[] arr, int n) {

        return Arrays.copyOf(arr, Math.min(arr.length, n));
    }

    //reverse the sorted data
    public static int[] reverseArray(int[] arr) {
        int[] reversed = Arrays.copyOf(arr, arr.length);
        for (int i = 0, j = reversed.length - 1; i < j; i++, j--) {
            int temp = reversed[i];
            reversed[i] = reversed[j];
            reversed[j] = temp;
        }
        return reversed;
    }


}

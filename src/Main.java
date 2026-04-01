import org.knowm.xchart.*;
import org.knowm.xchart.style.Styler;
import java.io.IOException;
import java.util.Arrays;

class Main {

    static final int[] INPUT_SIZES = {500, 1000, 2000, 4000, 8000, 16000, 32000, 64000, 128000, 250000};
    static final int REPEAT = 10;
    static final String CVS_PATH = "all_stocks_5yr.csv";
    static  final String[] ALGO_NAMES = {"Quick Sort", "Insertion Sort", "Merge Sort", "Shell Sort", "Radix Sort"};
    static final String[] INPUT_TYPE_NAMES = {"Random", "Sorted", "Reverse Sorted"};


    public static void main(String args[]) throws IOException {

        // Load the largest required dataset from the CSV file
        int[] fullData = DataReader.loadVolumes(CVS_PATH, INPUT_SIZES[INPUT_SIZES.length - 1]);
        System.out.println(fullData.length + "data loaded.\n");

        //result-> [inputType][algorithmIndex][sizeIndex]
        //inputTypes-> 0:random, 1:sorted, 2:reversed
        double[][][] results = new double[3][5][INPUT_SIZES.length];
        int[][] sortedArray = new int[INPUT_SIZES.length][];

        //EXPERIMENT1:RANDOM DATA
        System.out.println("Ex1:Random Data\n");
        for (int i = 0; i < INPUT_SIZES.length; i++) {
            int n = Math.min(INPUT_SIZES[i], fullData.length);
            for (int j = 0; j < 5; j++) {
                double totalMs = 0;
                int [] finalResults = null;
                for (int k = 0; k < REPEAT; k++) {
                    int[] data = DataReader.copyArray(fullData, n); // Reset data for each run
                    long startTime = System.nanoTime();
                    runAlgorithm(j, data); // Execute selected algorithm
                    long endTime = System.nanoTime();
                    totalMs += (endTime - startTime) / 1_000_000.0;
                    if (k == REPEAT-1) {
                        finalResults = data;
                    }
                }
                results[0][j][i] = totalMs/REPEAT; // Calculate average time

                if (j == 2) {
                    sortedArray[i] = finalResults;
                }
            }
        }

        //EXPERIMENT2:SORTED DATA
        System.out.println("Ex2:Sorted Data\n");
        for (int i = 0; i < INPUT_SIZES.length; i++) {
            int n = Math.min(INPUT_SIZES[i], fullData.length);
            for (int j = 0; j < 5; j++) {
                double totalMs = 0;
                for (int k = 0; k < REPEAT; k++) {
                    // Use the already sorted array as input
                    int[] data = DataReader.copyArray(sortedArray[i]);
                    long startTime = System.nanoTime();
                    runAlgorithm(j, data); // Execute selected algorithm
                    long endTime = System.nanoTime();
                    totalMs += (endTime - startTime) / 1_000_000.0;
                }
                results[1][j][i] = totalMs/REPEAT; // Calculate average time
            }
        }

        //EXPERIMENT3:REVERSE ORDER DATA
        System.out.println("Ex3:Reversed Data\n");
        for (int i = 0; i < INPUT_SIZES.length; i++) {
            int n = Math.min(INPUT_SIZES[i], fullData.length);
            // Reverse the sorted array to create the "Reverse Sorted" case
            int[] reversedA = DataReader.reverseArray(sortedArray[i]);
            for (int j = 0; j < 5; j++) {
                double totalMs = 0;
                for (int k = 0; k < REPEAT; k++) {
                    int[] data = DataReader.copyArray(reversedA);
                    long startTime = System.nanoTime();
                    runAlgorithm(j, data); // Execute selected algorithm
                    long endTime = System.nanoTime();
                    totalMs += (endTime - startTime) / 1_000_000.0;
                }
                results[2][j][i] = totalMs/REPEAT; // Calculate average time
            }
        }

        // Print the final result table to the console
        printTable(results);

        int[] inputAxis = new int[INPUT_SIZES.length];
        for (int i = 0; i < INPUT_SIZES.length; i++) {
            inputAxis[i] = Math.min(INPUT_SIZES[i], fullData.length);
        }

        // Generate performance charts for each data distribution
        showAndSaveChart("Tests on Random Data", inputAxis, results[0]);
        showAndSaveChart("Tests on Sorted Data", inputAxis, results[1]);
        showAndSaveChart("Tests on Reverse Sorted Data", inputAxis, results[2]);

        // Generate logarithmic scale charts for better visualization of small values
        showAndSaveChartLog("Tests on Random Data (Log Scale)", inputAxis, results[0]);
        showAndSaveChartLog("Tests on Sorted Data (Log Scale)", inputAxis, results[1]);
        showAndSaveChartLog("Tests on Reverse Sorted Data (Log Scale)", inputAxis, results[2]);

        // Generate individual comparison charts for each algorithm
        for (int a = 0; a < 5; a++) {
            //yAxis[0]:random, yAxis[1]:sorted, yAxis[2]:reversed
            double[][] yAxis = new double[3][INPUT_SIZES.length];
            for (int i = 0; i < 3; i++) {
                yAxis[i] = results[i][a];
            }
            showAndSaveChartPerAlgo(ALGO_NAMES[a], inputAxis, yAxis);
        }
    }

    public static void showAndSaveChart(String title, int[] xAxis, double[][] yAxis) throws IOException {
        // Create Chart
        XYChart chart = new XYChartBuilder().width(800).height(600).title(title)
                .yAxisTitle("Time in Milliseconds").xAxisTitle("Input Size").build();

        // Convert x axis to double[]
        double[] doubleX = Arrays.stream(xAxis).asDoubleStream().toArray();

        // Customize Chart
        chart.getStyler().setLegendPosition(Styler.LegendPosition.InsideNE);
        chart.getStyler().setDefaultSeriesRenderStyle(XYSeries.XYSeriesRenderStyle.Line);

        // Add a plot for a sorting algorithm
        for (int i = 0; i < ALGO_NAMES.length; i++) {
            chart.addSeries(ALGO_NAMES[i], doubleX, yAxis[i]);
        }

        // Save the chart as PNG
        BitmapEncoder.saveBitmap(chart, title + ".png", BitmapEncoder.BitmapFormat.PNG);

        // Show the chart
        new SwingWrapper(chart).displayChart();
    }

    public static void showAndSaveChartLog(String title, int[] xAxis, double[][] yAxis) throws IOException {
        XYChart chart = new XYChartBuilder().width(800).height(600).title(title)
                .yAxisTitle("Time in Milliseconds").xAxisTitle("Input Size").build();

        // Convert x axis to double[]
        double[] doubleX = Arrays.stream(xAxis).asDoubleStream().toArray();

        // Customize Chart
        chart.getStyler().setLegendPosition(Styler.LegendPosition.InsideNE);
        chart.getStyler().setDefaultSeriesRenderStyle(XYSeries.XYSeriesRenderStyle.Line);

        //y eksenini logaritmik yapar
        chart.getStyler().setYAxisLogarithmic(true);

        // Add a plot for a sorting algorithm
        for (int i = 0; i < ALGO_NAMES.length; i++) {
            double[] safeY = Arrays.copyOf(yAxis[i], yAxis[i].length);
            for (int j = 0; j < safeY.length; j++) {
                if (safeY[j] < 0.01) safeY[j] = 0.01;
            }

            chart.addSeries(ALGO_NAMES[i], doubleX, safeY);
        }
        // Save the chart as PNG
        BitmapEncoder.saveBitmap(chart, title + ".png", BitmapEncoder.BitmapFormat.PNG);

        // Show the chart
        new SwingWrapper(chart).displayChart();
    }

    public static void showAndSaveChartPerAlgo(String algorithmName, int[] xAxis, double[][] yAxis) throws IOException {
        String title = algorithmName + " - Input Type Comparison";

        //Create chart
        XYChart chart = new XYChartBuilder().width(800).height(600).title(title)
                .yAxisTitle("Time in Milliseconds").xAxisTitle("Input Size").build();

        //convert x axis to double[]
        double[] doubleX = Arrays.stream(xAxis).asDoubleStream().toArray();

        //customize chart
        chart.getStyler().setLegendPosition(Styler.LegendPosition.InsideNE);
        chart.getStyler().setDefaultSeriesRenderStyle(XYSeries.XYSeriesRenderStyle.Line);

        //3 input tipi için de birer seri -> random, sorted, reversed
        for (int i = 0; i < INPUT_TYPE_NAMES.length; i++) {
            chart.addSeries(INPUT_TYPE_NAMES[i], doubleX, yAxis[i]);
        }

        // Save the chart as PNG
        BitmapEncoder.saveBitmap(chart, title + ".png", BitmapEncoder.BitmapFormat.PNG);

        // Show the chart
        new SwingWrapper(chart).displayChart();

    }

    // Method to direct the execution to the correct sorting class based on index
    public static void runAlgorithm(int algorithmIndex, int[] data) {
        switch (algorithmIndex) {
            case 0: QuickSort.quickSort(data, 0, data.length - 1);
                break;
            case 1: InsertionSort.insertionSort(data);
                break;
            case 2: MergeSort.mergeSort(data);
                break;
            case 3: ShellSort.shellSort(data);
                break;
            case 4: RadixSort.radixSort(data);
                break;

        }
    }

    // Method to format and print the final average times in a table
    public static void printTable(double[][][] results) {
        String[] inputTypes = {"Random", "Sorted", "Reversed"};
        System.out.println("==========RESULTS==========");

        System.out.printf("%-18s", "Algorithm");
        for (int size : INPUT_SIZES) {
            System.out.printf("%10d", size);
        }
        System.out.println();

        for (int type = 0; type < 3; type++) {
            System.out.println("\n--- " + inputTypes[type] + " Data ---");
            for (int algo = 0; algo < 5; algo++) {
                System.out.printf("%-18s", ALGO_NAMES[algo]);
                for (int sizeIdx = 0; sizeIdx < INPUT_SIZES.length; sizeIdx++) {
                    System.out.printf("%10.3f", results[type][algo][sizeIdx]);
                }
                System.out.println();
            }
        }
    }
}

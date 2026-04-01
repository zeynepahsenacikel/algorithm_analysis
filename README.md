# Sorting Algorithms Performance Analysis
This project is a comprehensive performance benchmarking tool developed for the BBM204 Software Laboratory II course. It analyzes and compares the efficiency of five different sorting algorithms across various input sizes and data distributions using real-world stock market volume data.


## 📊 Overview
* The system loads stock market data from a CSV file and conducts controlled experiments to measure the execution time of sorting algorithms. The results are visualized through performance charts and formatted tables.

* Algorithms Implemented:

* Quick Sort: Iterative implementation using a manual stack to avoid recursion depth issues.

* Merge Sort: Bottom-up (iterative) implementation to ensure O(nlogn) performance.

* Insertion Sort: Standard O(n^2) algorithm, used as a baseline for comparison.

* Shell Sort: Optimized version of insertion sort using Knuth's gap sequence (h=3h+1).

* Radix Sort: Non-comparative integer sorting algorithm implemented with Counting Sort as a stable sub-routine.


## 🧪 Experimental Setup
The performance is tested under three different data scenarios:

* Random Data: Raw data extracted directly from the CSV.

* Sorted Data: Data that is already in ascending order.

* Reverse Sorted Data: Data sorted in descending order to test worst-case scenarios.

* Input Sizes: {500, 1000, 2000, 4000, 8000, 16000, 32000, 64000, 128000, 250000}.
Repetitions: Each test is repeated 10 times to calculate the average execution time in milliseconds.


## 📈 Visualization
* The project utilizes the XChart library to generate several types of visualizations:

* Linear Scale Charts: General performance comparison.

* Logarithmic Scale Charts: Better visualization of fast algorithms (O(nlogn) vs O(n2).

* Algorithm-Specific Charts: Comparing how a single algorithm behaves across different input types (Random vs. Sorted vs. Reversed).


## 🛠 Project Structure
* DataReader.java: Handles CSV parsing and array utility functions (copying, reversing).

* Main.java: The experiment controller that manages the test loops, time measurements, and chart generation.

* Sort Classes: Individual implementations for QuickSort, MergeSort, InsertionSort, ShellSort, and RadixSort.
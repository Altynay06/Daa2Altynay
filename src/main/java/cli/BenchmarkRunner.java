package daaa2altynay.cli;

import daaa2altynay.algorithms.InsertionSort;
import daaa2altynay.metrics.PerformanceTracker;

import java.util.Random;

public class BenchmarkRunner {
    public static void main(String[] args) {
        int[] sizes = {100, 1000, 10000, 100000};

        for (int n : sizes) {
            int[] array = generateRandomArray(n);
            InsertionSort sorter = new InsertionSort();
            PerformanceTracker tracker = new PerformanceTracker();

            sorter.sort(array, tracker);

            System.out.println("Array size: " + n);
            System.out.println("Time (ms): " + tracker.getElapsedTimeMs());
            System.out.println("Comparisons: " + tracker.getComparisons());
            System.out.println("Swaps: " + tracker.getSwaps());
            System.out.println("Array accesses: " + tracker.getAccesses());
            System.out.println("---------------------------");
        }
    }

    private static int[] generateRandomArray(int n) {
        Random rand = new Random();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = rand.nextInt(1_000_000);
        }
        return arr;
    }
}

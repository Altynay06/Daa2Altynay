package daaa2altynay.algorithms;

import daaa2altynay.metrics.PerformanceTracker;

public class InsertionSort implements SortingAlgorithm {

    @Override
    public void sort(int[] a, PerformanceTracker t) {
        if (a == null || a.length <= 1) return;

        t.reset();
        t.start();

        int n = a.length;
        for (int i = 1; i < n; i++) {
            int current = a[i];
            int j = i - 1;

            while (j >= 0) {
                t.incrementComparisons();
                t.incrementAccesses(2);

                if (a[j] > current) {
                    a[j + 1] = a[j];
                    t.incrementAccesses(2);
                    t.incrementSwaps();
                    j--;
                } else {
                    break;
                }
            }
            a[j + 1] = current;
            t.incrementAccesses(1);
        }

        t.stop();
    }
}

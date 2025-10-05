package daaa2altynay.algorithms;

import daaa2altynay.metrics.PerformanceTracker;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class InsertionSortTest {

    @Test
    public void testEmptyArray() {
        InsertionSort sorter = new InsertionSort();
        int[] arr = {};
        sorter.sort(arr, new PerformanceTracker());
        assertArrayEquals(new int[]{}, arr);
    }

    @Test
    public void testSingleElement() {
        InsertionSort sorter = new InsertionSort();
        int[] arr = {5};
        sorter.sort(arr, new PerformanceTracker());
        assertArrayEquals(new int[]{5}, arr);
    }

    @Test
    public void testDuplicates() {
        InsertionSort sorter = new InsertionSort();
        int[] arr = {2, 2, 1, 3, 3};
        sorter.sort(arr, new PerformanceTracker());
        assertArrayEquals(new int[]{1, 2, 2, 3, 3}, arr);
    }

    @Test
    public void testSortedArray() {
        InsertionSort sorter = new InsertionSort();
        int[] arr = {1,2,3,4,5};
        sorter.sort(arr, new PerformanceTracker());
        assertArrayEquals(new int[]{1,2,3,4,5}, arr);
    }

    @Test
    public void testReverseArray() {
        InsertionSort sorter = new InsertionSort();
        int[] arr = {5,4,3,2,1};
        sorter.sort(arr, new PerformanceTracker());
        assertArrayEquals(new int[]{1,2,3,4,5}, arr);
    }
}

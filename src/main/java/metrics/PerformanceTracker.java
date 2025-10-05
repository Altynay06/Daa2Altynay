package daaa2altynay.metrics;

public class PerformanceTracker {
    private long comparisons = 0;
    private long swaps = 0;
    private long accesses = 0;
    private long startTime;
    private long endTime;

    public void reset() {
        comparisons = 0;
        swaps = 0;
        accesses = 0;
    }

    public void start() { startTime = System.nanoTime(); }
    public void stop() { endTime = System.nanoTime(); }

    public void incrementComparisons() { comparisons++; }
    public void incrementSwaps() { swaps++; }
    public void incrementAccesses(int n) { accesses += n; }

    public long getComparisons() { return comparisons; }
    public long getSwaps() { return swaps; }
    public long getAccesses() { return accesses; }
    public double getElapsedTimeMs() { return (endTime - startTime)/1_000_000.0; }
}

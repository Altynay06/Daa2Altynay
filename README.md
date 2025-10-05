# Daa2Altynay – InsertionSort

## Overview
This project implements the **InsertionSort** algorithm in Java as part of Assignment 2 for the **Design and Analysis of Algorithms** course.  
The aim is to analyze algorithmic complexity, measure performance metrics, and validate theoretical predictions through benchmarks.

## Features
- **InsertionSort Algorithm**
  - Stable, in-place sorting
  - Optimized for nearly sorted data (early exit)
- **PerformanceTracker**
  - Counts comparisons, swaps, array accesses, and measures runtime
- **BenchmarkRunner**
  - CLI for testing different input sizes
- **Unit Tests**
  - JUnit 5 tests covering edge cases (empty array, single element, duplicates, sorted/reversed arrays)

## Project Structure

Daa2Altynay/
├── src/main/java/
│ ├── algorithms/InsertionSort.java
│ ├── metrics/PerformanceTracker.java
│ └── cli/BenchmarkRunner.java
├── src/test/java/
│ └── algorithms/InsertionSortTest.java
├── docs/
│ ├── analysis-report.pdf
│ └── performance-plots/
├── README.md
└── pom.xml

markdown
Копировать код

## Usage

### 1. Build
Make sure you have **Java 17** and **Maven** installed.  
Build the project:

```bash
mvn clean install
2. Run Benchmarks
Use the CLI to test different input sizes:

bash
Копировать код
java -cp target/Daa2Altynay-1.0-SNAPSHOT.jar cli.BenchmarkRunner
This will output metrics for runtime, comparisons, swaps, and array accesses.

3. Run Unit Tests
Run all JUnit 5 tests:

bash
Копировать код
mvn test
Performance Analysis
Benchmarks were run for input sizes 100, 1000, 5000, 10000.
Metrics collected include:

Runtime (ms)

Comparisons

Swaps

Array accesses

Graphs and detailed analysis are available in docs/performance-plots/ and docs/analysis-report.pdf.

Notes
Early exit optimization improves performance for nearly sorted arrays.

The algorithm is suitable for small datasets but inefficient for large datasets due to O(n²) complexity.

For large arrays, consider using MergeSort, QuickSort, or HeapSort.

Authors
Altynay Bolatova – Implementation, benchmarking, analysis

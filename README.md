# Assignment 3: Sorting and Searching Algorithm Analysis System

## Project Overview

This Java project implements and compares three algorithms:

- Basic sorting: Bubble Sort
- Advanced sorting: Merge Sort
- Searching: Binary Search

The goal is to measure practical execution time with `System.nanoTime()` and compare how the algorithms behave with different input sizes and input types.

## Algorithm Descriptions

### Bubble Sort

Bubble Sort compares neighboring elements and swaps them if they are in the wrong order. The largest unsorted value moves to the end of the array after each pass.

- Best case: O(n), when the array is already sorted and no swaps are needed
- Average case: O(n^2)
- Worst case: O(n^2)

### Merge Sort

Merge Sort divides the array into smaller halves, recursively sorts each half, and merges the sorted halves back together.

- Best case: O(n log n)
- Average case: O(n log n)
- Worst case: O(n log n)

### Binary Search

Binary Search checks the middle element of a sorted array and removes half of the remaining search space after each comparison.

- Best case: O(1)
- Average case: O(log n)
- Worst case: O(log n)

Binary Search requires a sorted array because the algorithm decides whether to continue on the left or right half by comparing the target with the middle value.

## Experimental Results

The program tests arrays with sizes 10, 100, 1000, and 5000. Each size is tested with random and already sorted input.

| Size | Input | Bubble Sort (ns) | Merge Sort (ns) | Binary Search (ns) |
| ---: | :--- | ---: | ---: | ---: |
| 10 | Random | 5,900 | 7,600 | 2,500 |
| 10 | Sorted | 3,900 | 7,200 | 1,800 |
| 100 | Random | 276,600 | 164,900 | 3,600 |
| 100 | Sorted | 5,700 | 24,200 | 1,200 |
| 1000 | Random | 5,986,300 | 204,600 | 2,700 |
| 1000 | Sorted | 7,000 | 179,500 | 1,600 |
| 5000 | Random | 19,388,700 | 2,651,300 | 3,700 |
| 5000 | Sorted | 4,600 | 2,047,900 | 2,000 |

Actual times can change between runs because they depend on the computer, JVM warm-up, and current system load.

## Analysis

Merge Sort is usually faster than Bubble Sort for medium and large arrays because Merge Sort has O(n log n) complexity, while Bubble Sort has O(n^2) complexity. For very small arrays, the difference can be small because overhead such as method calls and recursion can affect the result.

As input size grows, Bubble Sort becomes much slower because the number of comparisons grows quadratically. Merge Sort scales better because it divides the problem into smaller parts and performs a logarithmic number of merge levels.

Sorted input improves Bubble Sort in this implementation because it stops early when no swaps happen. Merge Sort still follows the same divide-and-merge process, so sorted input does not change its Big-O complexity much.

The results match the expected Big-O complexity: Bubble Sort becomes inefficient on larger arrays, Merge Sort stays more stable, and Binary Search remains very fast because it only checks a small number of positions.

Binary Search is more efficient than Linear Search for sorted arrays because it eliminates half of the remaining elements at every step. It cannot work correctly on unsorted arrays because the comparison with the middle element would not reliably show which half contains the target.

## Screenshots

Terminal output screenshots from different runs:

![Terminal run 1](docs/screenshots/terminal-run-1.png)

![Terminal run 2](docs/screenshots/terminal-run-2.png)

![Terminal run 3](docs/screenshots/terminal-run-3.png)

The raw output is also saved in `docs/results/latest-output.txt`.

## Reflection

This assignment helped show the difference between theoretical complexity and practical execution time. Big-O explains the growth pattern, while actual nanosecond measurements also depend on implementation details, array size, JVM behavior, and the machine running the program.

The main challenge was designing the experiment so that each algorithm receives the same input without one algorithm modifying the data for another test. To solve this, the program copies arrays before sorting them.

## How to Run

Compile:

```bash
javac -d out src/*.java
```

Run:

```bash
java -cp out Main
```

import java.util.Arrays;

public class Experiment {
    private final Sorter sorter;
    private final Searcher searcher;

    public Experiment(Sorter sorter, Searcher searcher) {
        this.sorter = sorter;
        this.searcher = searcher;
    }

    public long measureSortTime(int[] arr, String type) {
        int[] copy = Arrays.copyOf(arr, arr.length);
        long startTime = System.nanoTime();

        if ("basic".equalsIgnoreCase(type)) {
            sorter.basicSort(copy);
        } else if ("advanced".equalsIgnoreCase(type)) {
            sorter.advancedSort(copy);
        } else {
            throw new IllegalArgumentException("Unknown sort type: " + type);
        }

        return System.nanoTime() - startTime;
    }

    public long measureSearchTime(int[] arr, int target) {
        int[] sortedCopy = Arrays.copyOf(arr, arr.length);
        sorter.advancedSort(sortedCopy);

        long startTime = System.nanoTime();
        searcher.search(sortedCopy, target);
        return System.nanoTime() - startTime;
    }

    public void runAllExperiments() {
        int[] sizes = {10, 100, 1000, 5000};
        System.out.println("Assignment 3: Sorting and Searching Algorithm Analysis System");
        System.out.println("Basic sorting algorithm: Bubble Sort");
        System.out.println("Advanced sorting algorithm: Merge Sort");
        System.out.println("Searching algorithm: Binary Search");
        System.out.println();

        System.out.printf("%-10s %-12s %-18s %-18s %-18s%n",
                "Size", "Input", "Bubble Sort (ns)", "Merge Sort (ns)", "Binary Search (ns)");
        System.out.println("----------------------------------------------------------------------------");

        for (int size : sizes) {
            int[] randomArray = sorter.generateRandomArray(size);
            int[] sortedArray = sorter.generateSortedArray(size);

            runExperimentRow(size, "Random", randomArray);
            runExperimentRow(size, "Sorted", sortedArray);
        }

        System.out.println();
        System.out.println("Small random array example before and after Merge Sort:");
        int[] exampleArray = sorter.generateRandomArray(10);
        sorter.printArray(exampleArray);
        sorter.advancedSort(exampleArray);
        sorter.printArray(exampleArray);
    }

    private void runExperimentRow(int size, String inputType, int[] arr) {
        int target = arr[arr.length / 2];
        long basicSortTime = measureSortTime(arr, "basic");
        long advancedSortTime = measureSortTime(arr, "advanced");
        long searchTime = measureSearchTime(arr, target);

        System.out.printf("%-10d %-12s %-18d %-18d %-18d%n",
                size, inputType, basicSortTime, advancedSortTime, searchTime);
    }
}

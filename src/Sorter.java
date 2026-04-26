import java.util.Arrays;
import java.util.Random;

public class Sorter {
    private final Random random;

    public Sorter() {
        this.random = new Random();
    }

    public void basicSort(int[] arr) {
        bubbleSort(arr);
    }

    public void advancedSort(int[] arr) {
        if (arr == null || arr.length < 2) {
            return;
        }

        int[] temp = new int[arr.length];
        mergeSort(arr, temp, 0, arr.length - 1);
    }

    public void printArray(int[] arr) {
        System.out.println(Arrays.toString(arr));
    }

    public int[] generateRandomArray(int size) {
        int[] arr = new int[size];

        for (int i = 0; i < size; i++) {
            arr[i] = random.nextInt(size * 10 + 1);
        }

        return arr;
    }

    public int[] generateSortedArray(int size) {
        int[] arr = new int[size];

        for (int i = 0; i < size; i++) {
            arr[i] = i + 1;
        }

        return arr;
    }

    private void bubbleSort(int[] arr) {
        if (arr == null || arr.length < 2) {
            return;
        }

        // Repeatedly move the largest remaining value toward the end.
        for (int pass = 0; pass < arr.length - 1; pass++) {
            boolean swapped = false;

            for (int i = 0; i < arr.length - pass - 1; i++) {
                if (arr[i] > arr[i + 1]) {
                    int temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                    swapped = true;
                }
            }

            if (!swapped) {
                break;
            }
        }
    }

    private void mergeSort(int[] arr, int[] temp, int left, int right) {
        if (left >= right) {
            return;
        }

        // Split the array, sort each half, then merge the sorted halves.
        int middle = left + (right - left) / 2;
        mergeSort(arr, temp, left, middle);
        mergeSort(arr, temp, middle + 1, right);
        merge(arr, temp, left, middle, right);
    }

    private void merge(int[] arr, int[] temp, int left, int middle, int right) {
        int i = left;
        int j = middle + 1;
        int k = left;

        while (i <= middle && j <= right) {
            if (arr[i] <= arr[j]) {
                temp[k] = arr[i];
                i++;
            } else {
                temp[k] = arr[j];
                j++;
            }
            k++;
        }

        while (i <= middle) {
            temp[k] = arr[i];
            i++;
            k++;
        }

        while (j <= right) {
            temp[k] = arr[j];
            j++;
            k++;
        }

        for (int index = left; index <= right; index++) {
            arr[index] = temp[index];
        }
    }
}
